package com.cafe.service;

import com.cafe.entity.Product;
import com.cafe.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

        private final ProductRepository productRepository;

        @PostConstruct
        public void initData() {
                if (productRepository.count() == 0) {
                        productRepository.save(Product.builder()
                                        .name("아메리카노")
                                        .price(3000)
                                        .description("진하고 풍미 깊은 에스프레소와 뜨거운 물의 조화")
                                        .category("커피")
                                        .imageUrl(
                                                        "https://images.unsplash.com/photo-1509042239860-f550ce710b93?auto=format&fit=crop&w=400&q=80")
                                        .build());

                        productRepository.save(Product.builder()
                                        .name("얼그레이 티")
                                        .price(3500)
                                        .description("베르가못 향이 어우러진 클래식 홍차")
                                        .category("티")
                                        .imageUrl(
                                                        "https://images.unsplash.com/photo-1597481499750-3e6b22637e12?auto=format&fit=crop&w=400&q=80")
                                        .build());

                        productRepository.save(Product.builder()
                                        .name("오렌지 주스")
                                        .price(4000)
                                        .description("신선한 오렌지를 착즙한 상큼한 주스")
                                        .category("주스")
                                        .imageUrl(
                                                        "https://images.unsplash.com/photo-1613478223719-2ab802602423?auto=format&fit=crop&w=400&q=80")
                                        .build());

                        productRepository.save(Product.builder()
                                        .name("딸기 스무디")
                                        .price(4500)
                                        .description("달콤하고 시원한 딸기 블렌드")
                                        .category("스무디")
                                        .imageUrl(
                                                        "https://images.unsplash.com/photo-1505252585461-04db1eb84625?auto=format&fit=crop&w=400&q=80")
                                        .build());
                }
        }

        public List<Product> getAllProducts() {
                return productRepository.findAll();
        }

        public Product getProduct(Long id) {
                return productRepository.findById(id)
                                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));
        }
}
