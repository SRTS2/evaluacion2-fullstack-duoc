package com.guardianacademy.bff.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

// Actúa como un Proxy/Factory hacia el microservicio real
@FeignClient(name = "inventory-service", url = "http://localhost:8081") 
public interface InventoryClient {

    @GetMapping("/api/inventory")
    String getInventoryData(); // Aquí luego mapearemos objetos reales, por ahora probamos la conexión
}