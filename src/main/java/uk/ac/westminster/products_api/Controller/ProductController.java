package uk.ac.westminster.products_api.Controller;

import org.springframework.web.bind.annotation.*;
import uk.ac.westminster.products_api.Product.DigitalProduct;
import uk.ac.westminster.products_api.Product.Product;
import uk.ac.westminster.products_api.Service.ProductService;

import java.util.List;

@RestController
public class ProductController {

    // Spring creates the ProductService and hands it over

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public List<Product> findAll() {
        return productService.findAll();
    }

    @GetMapping("/products/{id}")
    public Product findById(@PathVariable Long id){
        return productService.findById(id);
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product) {
        //Product is abstract, so this endpoint accepts DigitalProduct instead
        return productService.addProduct(product);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }

    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name){
        return productService.findByName(name);
    }

    @GetMapping("/products/summeries")
    public List<String> getSummaries(){
        return productService.getAllSummaries();
    }
}

