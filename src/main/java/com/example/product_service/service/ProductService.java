package com.example.product_service.service;

import com.example.product_service.dto.entity.Category;
import com.example.product_service.dto.entity.Product;
import com.example.product_service.dto.request.ProductRequest;
import com.example.product_service.dto.response.ProductResponse;
import com.example.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {
  private final ProductRepository mapper;
  private final RestTemplate restTemplate;

  private Category fetchCategory(UUID categoryId) {
    // service id in Eureka: category-service
    String url = "http://category-service/api/v1/categories/" + categoryId;
    return restTemplate.getForObject(url, Category.class);
  }

  public List<ProductResponse> list() {
    return mapper.findAll().stream()
            .map(p -> new ProductResponse(
                    p.getProductId(),
                    p.getName(),
                    p.getPrice(),
                    p.getCategoryId(),
                    fetchCategory(p.getCategoryId())
            ))
            .toList();
  }

  public ProductResponse get(UUID id) {
    Product p = mapper.findById(id);
    if (p == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
    return new ProductResponse(p.getProductId(), p.getName(), p.getPrice(), p.getCategoryId(), fetchCategory(p.getCategoryId()));
  }

  public ProductResponse create(ProductRequest req) {
    // validate category exists (optional but recommended)
    fetchCategory(req.categoryId());

    Product p = new Product();
    p.setProductId(UUID.randomUUID());
    p.setName(req.name());
    p.setPrice(req.price());
    p.setCategoryId(req.categoryId());
    mapper.insert(p);
    return get(p.getProductId());
  }

  public ProductResponse update(UUID id, ProductRequest req) {
    Product existing = mapper.findById(id);
    if (existing == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");

    fetchCategory(req.categoryId());

    existing.setName(req.name());
    existing.setPrice(req.price());
    existing.setCategoryId(req.categoryId());
    mapper.update(existing);
    return get(id);
  }

  public void delete(UUID id) {
    get(id);
    mapper.delete(id);
  }
}
