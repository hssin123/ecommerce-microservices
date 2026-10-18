package org.example.authservice.controllers;


import lombok.AllArgsConstructor;
import org.example.authservice.models.Client;
import org.example.authservice.models.Driver;
import org.example.authservice.requests.ClientRequest;
import org.example.authservice.requests.DriverRequest;
import org.example.authservice.requests.ProviderRequest;
import org.example.authservice.requests.SuccessMessageRequest;
import org.example.authservice.service.DriverService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/driver")
@AllArgsConstructor
public class DriverController {

    private final DriverService driverService;

    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@RequestBody DriverRequest driverRequest) {
        try {
            driverService.register(driverRequest);
            return ResponseEntity.ok(new SuccessMessageRequest("Driver registered successfully!"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/getDriver")
    public List<Driver> getDriver() {
        return driverService.allDrivers();
    }

    @GetMapping("/getbyId/{id}")
    public Driver getDriverById(@PathVariable Long id) {
        return driverService.driverById(id);

    }

//    @PutMapping("/updateDriver/{id}")
//    public Driver updateDriver(@PathVariable Long id, @RequestBody DriverRequest driver) {
//        return driverService.updatedriver(id, driver);
//    }

    @PutMapping(value = "/update/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Driver> updateDriver(
            @PathVariable Long id,
            @ModelAttribute DriverRequest driverRequest,
            @RequestPart(value = "image", required = false) MultipartFile image
    ) throws IOException {

        Driver updated = driverService.updatedriver(id, driverRequest, image);
        return ResponseEntity.ok(updated);
    }


    @DeleteMapping("/deletDriver/{id}")
    public void deleteDriver(@PathVariable Long id) {
        driverService.deletedriver(id);
    }
}
