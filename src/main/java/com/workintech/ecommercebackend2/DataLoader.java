package com.workintech.ecommercebackend2;

import com.workintech.ecommercebackend2.entity.*;
import com.workintech.ecommercebackend2.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {

        // rolleri ekle
        if (roleRepository.count() == 0) {
            Role customer = new Role();
            customer.setName("Müşteri");
            roleRepository.save(customer);

            Role admin = new Role();
            admin.setName("Yönetici");
            roleRepository.save(admin);

            Role store = new Role();
            store.setName("Mağaza");
            roleRepository.save(store);

            System.out.println("Roles loaded!");
        }

        // ürünler zaten varsa tekrar ekleme
        if (productRepository.count() > 0) {
            System.out.println("Products already loaded, skipping...");
            return;
        }

        System.out.println("Loading data from API...");

        RestTemplate restTemplate = new RestTemplate();

        // kategorileri çek
        String categoryUrl = "https://workintech-fe-ecommerce.onrender.com/categories";
        List<Map<String, Object>> categories = restTemplate.getForObject(categoryUrl, List.class);

        if (categories != null) {
            for (Map<String, Object> c : categories) {
                Category category = new Category();
                category.setTitle((String) c.get("title"));
                category.setImg((String) c.get("img"));
                category.setGender((String) c.get("gender"));
                category.setRating(Double.parseDouble(c.get("rating").toString()));
                categoryRepository.save(category);
            }
            System.out.println("Categories loaded: " + categories.size());
        }

        // ürünleri çek
        String productUrl = "https://workintech-fe-ecommerce.onrender.com/products?limit=1000&offset=0";
        Map<String, Object> response = restTemplate.getForObject(productUrl, Map.class);

        if (response == null || !response.containsKey("products")) {
            System.out.println("No products found!");
            return;
        }

        List<Map<String, Object>> products = (List<Map<String, Object>>) response.get("products");
        List<Category> allCategories = categoryRepository.findAll();

        for (Map<String, Object> p : products) {
            try {
                Product product = new Product();
                product.setName((String) p.get("name"));
                product.setDescription((String) p.get("description"));
                product.setPrice(Double.parseDouble(p.get("price").toString()));
                product.setStock(Integer.parseInt(p.get("stock").toString()));
                product.setRating(Double.parseDouble(p.get("rating").toString()));
                product.setSellCount(Integer.parseInt(p.get("sell_count").toString()));

                // kategori eşleştir
                Object categoryIdObj = p.get("category_id");
                if (categoryIdObj != null && !allCategories.isEmpty()) {
                    Long apiCategoryId = Long.valueOf(categoryIdObj.toString());
                    if (apiCategoryId <= allCategories.size()) {
                        product.setCategory(allCategories.get(apiCategoryId.intValue() - 1));
                    }
                }

                // görselleri ekle
                List<Map<String, Object>> images = (List<Map<String, Object>>) p.get("images");
                if (images != null && !images.isEmpty()) {
                    List<Image> imageList = new ArrayList<>();
                    for (Map<String, Object> img : images) {
                        Image image = new Image();
                        image.setUrl((String) img.get("url"));
                        image.setProduct(product);
                        imageList.add(image);
                    }
                    product.setImages(imageList);
                }

                productRepository.save(product);

            } catch (Exception e) {
                System.out.println("Error loading product: " + e.getMessage());
            }
        }

        System.out.println("Products loaded: " + products.size());
    }
}
