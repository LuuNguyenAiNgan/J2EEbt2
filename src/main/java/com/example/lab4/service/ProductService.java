package com.example.lab4.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.lab4.model.Category;
import com.example.lab4.model.Product;

@Service
public class ProductService {

    private final List<Product> listProduct = new ArrayList<>();

    // ✅ tạo data mẫu
    public ProductService() {
        Category laptop = new Category(1, "Laptop");
        Category phone = new Category(2, "Điện thoại");

        listProduct.add(new Product(1, "Laptop 1", null, 30000L, laptop));
        listProduct.add(new Product(2, "Iphone 15", null, 50000L, phone));
    }

    public List<Product> getAll() {
        return listProduct;
    }

    public Product get(int id) {
        return listProduct.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void add(Product newProduct) {
        int maxId = listProduct.stream()
                .mapToInt(Product::getId)
                .max()
                .orElse(0);

        newProduct.setId(maxId + 1);
        listProduct.add(newProduct);
    }

    public void update(Product editProduct) {
        Product find = get(editProduct.getId());

        if (find != null) {
            find.setName(editProduct.getName());
            find.setPrice(editProduct.getPrice());
            find.setCategory(editProduct.getCategory());

            if (editProduct.getImage() != null) {
                find.setImage(editProduct.getImage());
            }
        }
    }

    public void delete(int id) {
        Product find = get(id);
        if (find != null) {
            listProduct.remove(find);
        }
    }

    public void updateImage(Product newProduct, MultipartFile imageProduct) {

        if (imageProduct == null || imageProduct.isEmpty()) {
            return;
        }

        String contentType = imageProduct.getContentType();

        if (contentType == null || !contentType.startsWith("image/")) {
            throw new IllegalArgumentException("Tệp tải lên không phải là hình ảnh!");
        }

        try {
            Path dirImages = Paths.get("src/main/resources/static/images");

            if (!Files.exists(dirImages)) {
                Files.createDirectories(dirImages);
            }

            String newFileName = UUID.randomUUID() + "_" + imageProduct.getOriginalFilename();
            Path pathFileUpload = dirImages.resolve(newFileName);

            Files.copy(imageProduct.getInputStream(), pathFileUpload, StandardCopyOption.REPLACE_EXISTING);

            newProduct.setImage(newFileName);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
