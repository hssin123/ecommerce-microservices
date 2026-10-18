package org.example.payment.clientfeign;


import org.example.payment.dtos.ClientResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "AUTH-SERVICE", url = "http://localhost:8070/client")
public interface ClientFeign {

    @GetMapping("/getbyId/{id}")
    ClientResponse getClientById(@PathVariable("id") Long id);
}
