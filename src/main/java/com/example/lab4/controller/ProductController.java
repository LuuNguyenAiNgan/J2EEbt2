package com.example.lab4.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.lab4.model.Category;
import com.example.lab4.model.Product;
import com.example.lab4.service.CategoryService;
import com.example.lab4.service.ProductService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    // List
    @GetMapping("")
    public String index(Model model) {
        model.addAttribute("listproduct", productService.getAll());
        return "product/products";
    }

    // Create GET
    @GetMapping("/create")
    public String create(Model model) {

        Product product = new Product();
        product.setCategory(new Category()); // ✅ fix null

        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.getAll());

        return "product/create";
    }

    // Create POST
    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("product") Product newProduct,
                         BindingResult result,
                         @RequestParam(value = "category.id", required = false) Integer categoryId,
                         @RequestParam("imageProduct") MultipartFile imageProduct,
                         Model model) {

        if (categoryId == null) {
            result.rejectValue("category", "error.category", "Vui lòng chọn danh mục");
        }

        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "product/create";
        }

        Category selectedCategory = categoryService.get(categoryId);
        newProduct.setCategory(selectedCategory);

        productService.updateImage(newProduct, imageProduct);
        productService.add(newProduct);

        return "redirect:/products";
    }

    // Edit GET
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {

        Product find = productService.get(id);

        if (find == null) {
            return "error/404";
        }

        if (find.getCategory() == null) {
            find.setCategory(new Category());
        }

        model.addAttribute("product", find);
        model.addAttribute("categories", categoryService.getAll());

        return "product/edit";
    }

    // Edit POST
    @PostMapping("/edit")
    public String edit(@Valid @ModelAttribute("product") Product editProduct,
                       BindingResult result,
                       @RequestParam(value = "category.id", required = false) Integer categoryId,
                       @RequestParam("imageProduct") MultipartFile imageProduct,
                       Model model) {

        if (categoryId == null) {
            result.rejectValue("category", "error.category", "Vui lòng chọn danh mục");
        }

        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "product/edit";
        }

        Category selectedCategory = categoryService.get(categoryId);
        editProduct.setCategory(selectedCategory);

        if (imageProduct != null && !imageProduct.isEmpty()) {
            productService.updateImage(editProduct, imageProduct);
        }

        productService.update(editProduct);

        return "redirect:/products";
    }

    // Delete
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        productService.delete(id);
        return "redirect:/products";
    }
}
