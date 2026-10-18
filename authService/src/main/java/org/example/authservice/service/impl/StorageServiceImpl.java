package org.example.authservice.service.impl;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;



    @Service
    public class StorageServiceImpl {

        private static final Logger log = LoggerFactory.getLogger(StorageServiceImpl.class);

        private final Path rootLocation = Paths.get("upload-dir");

        public String store(MultipartFile file) {
            try {
                if (file == null || file.isEmpty()) {
                    throw new RuntimeException("Empty file");
                }

                // Créer le dossier s'il n'existe pas
                Files.createDirectories(rootLocation);

                String originalFilename = StringUtils.cleanPath(
                        Objects.requireNonNull(file.getOriginalFilename())
                );

                String fileName = UUID.randomUUID() + "_" + originalFilename;

                Files.copy(
                        file.getInputStream(),
                        rootLocation.resolve(fileName),
                        StandardCopyOption.REPLACE_EXISTING
                );

                return fileName;

            } catch (Exception e) {
                log.error("Storage error", e);
                throw new RuntimeException("Storage failed: " + e.getMessage());
            }
        }

        public Resource loadFile(String filename) {
            try {
                Path file = rootLocation.resolve(filename);
                Resource resource = new UrlResource(file.toUri());

                if (resource.exists() && resource.isReadable()) {
                    return resource;
                }

                throw new RuntimeException("File not readable");

            } catch (MalformedURLException e) {
                throw new RuntimeException("File not found", e);
            }
        }

        public void delete(String filename) {
            try {
                Path file = rootLocation.resolve(filename);
                Files.deleteIfExists(file);
            } catch (IOException e) {
                throw new RuntimeException("Could not delete file: " + filename);
            }
        }
    }

