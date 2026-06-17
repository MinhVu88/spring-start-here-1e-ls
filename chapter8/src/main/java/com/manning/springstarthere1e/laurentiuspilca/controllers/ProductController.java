package com.manning.springstarthere1e.laurentiuspilca.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestParam;

import com.manning.springstarthere1e.laurentiuspilca.Product;
import com.manning.springstarthere1e.laurentiuspilca.ProductService;

@Controller
public class ProductController {
	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	// @RequestMapping(path = "/products", method = RequestMethod.POST)
	@PostMapping("/products")
	public String addProduct(
		// @RequestParam String name,
		// @RequestParam double price,
		Product p,
		Model model
	) {
		// Product p = new Product();
		// p.setName(name);
		// p.setPrice(price);

		this.productService.addProduct(p);
		
		var products = this.productService.findAll();
		model.addAttribute("products", products);

		return "products.html";
	}

	// @RequestMapping("/products")
	@GetMapping("/products")
	public String viewProducts(Model model) {
		model.addAttribute("products", this.productService.findAll());
		return "products.html";
	}
}
