package com.example.product_service.controller;

import com.example.product_service.dto.request.ProductRequest;
import com.example.product_service.dto.response.ProductResponse;
import com.example.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
  private final ProductService service;

  @GetMapping
  public List<ProductResponse> list() { return service.list(); }

  @GetMapping("/{id}")
  public ProductResponse get(@PathVariable UUID id) { return service.get(id); }

  @PostMapping
  public ProductResponse create(@Validated @RequestBody ProductRequest req) { return service.create(req); }

  @PutMapping("/{id}")
  public ProductResponse update(@PathVariable UUID id, @Validated @RequestBody ProductRequest req) {
    return service.update(id, req);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable UUID id) { service.delete(id); }
}
