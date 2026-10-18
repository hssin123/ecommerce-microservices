package com.example.gatwayservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.context.annotation.Bean;

import org.springframework.cloud.gateway.route.RouteLocator;

import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;


@SpringBootApplication
public class GatwayServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatwayServiceApplication.class, args);
    }

    RouteLocator routeLocator (RouteLocatorBuilder builder){
        return builder.routes()


                .route("category_route", r -> r.path("/Category/").uri("lb://CATEGORYSERVICE"))
                .route("product_route", r -> r.path("/product/").uri("lb://PRODUCTSERVICE"))
                .route("order_route", r -> r.path("/order/").uri("lb://ORDERSERVICE"))
                .route("driver_route", r -> r.path("/driver/").uri("lb://DRIVERSERVICE"))
                .route("auth_route", r -> r.path("/auth/").uri("lb://AUTHSERVICE"))


                .route("subcategory_route", r -> r.path("/SubCategory/").uri("lb://SUBCATEGORYSERVICE"))
                .build();
    }
    @Bean
    DiscoveryClientRouteDefinitionLocator locator(ReactiveDiscoveryClient rdc, DiscoveryLocatorProperties dlp){
        return new DiscoveryClientRouteDefinitionLocator(rdc,dlp);
    }

}
