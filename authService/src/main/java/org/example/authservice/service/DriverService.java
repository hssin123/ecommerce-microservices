package org.example.authservice.service;

import org.example.authservice.models.Driver;
import org.example.authservice.requests.DriverRequest;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.util.List;

public interface DriverService {




     void register(DriverRequest driverRequest);

    List<Driver> allDrivers();
    Driver driverById(Long id);
    Driver updatedriver(Long id, DriverRequest driverRequest, MultipartFile image) throws IOException;
    void deletedriver(Long id);
}
