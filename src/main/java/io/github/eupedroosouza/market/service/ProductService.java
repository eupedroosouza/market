package io.github.eupedroosouza.market.service;

import io.github.eupedroosouza.market.dto.CreateProductDTO;
import io.github.eupedroosouza.market.model.Product;
import io.github.eupedroosouza.market.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product createProduct(CreateProductDTO dto) {
        Product product = new Product();
        product.setName(dto.name());
        product.setDescription(dto.description());
        product.setImage(dto.image());
        product.setPrice(dto.price());
        product.setEnabled(true);
        return productRepository.save(product);
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public void deleteProduct(Product product) {
        productRepository.delete(product);
    }


    public Optional<Product> getProduct(long id) {
        return productRepository.findById(id);
    }

    public Page<Product> getPagedProducts(int page, int pageSize) {
        Pageable pageable = pageSize != -1 ? PageRequest.of(page, pageSize) : Pageable.unpaged();
        return productRepository.findAll(pageable);
    }


}
