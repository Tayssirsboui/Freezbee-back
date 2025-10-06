package com.genius.production.feign;

import com.genius.production.dto.ModeleDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "catalogue-service") // Eureka identifier (spring.application.name)
public interface CatalogueClient {

    @GetMapping("/catalogue/modeles/retrieve/{id}")
    ModeleDto getModeleById(@PathVariable("id") Long id);
}
