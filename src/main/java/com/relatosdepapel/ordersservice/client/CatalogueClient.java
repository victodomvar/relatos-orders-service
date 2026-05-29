package com.relatosdepapel.ordersservice.client;

import com.relatosdepapel.ordersservice.dto.BookResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "catalogue-service")
public interface CatalogueClient {

    @GetMapping("/api/books/{id}")
    BookResponse getBook(@PathVariable Long id);
}
