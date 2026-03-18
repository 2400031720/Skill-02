package controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import entity.Product;
import repository.ProductRepository;

@RestController
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    // ADD PRODUCTS
    @PostMapping("/add")
    public List<Product> add(@RequestBody List<Product> p) {
        return repo.saveAll(p);
    }

    // GET BY ID
    @GetMapping("/get/{id}")
    public Product get(@PathVariable int id) {
        return repo.findById(id).orElse(null);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public Product update(@PathVariable int id) {
        Product p = repo.findById(id).get();
        p.setPrice(9999);
        return repo.save(p);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        repo.deleteById(id);
        return "Deleted";
    }
}
