package uk.ac.westminster.products_api.Service;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.Exception.ProductNotFoundException;
import uk.ac.westminster.products_api.Product.Product;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository = repository;
    }

    public List<Product> findAll(){
        return repository.findAll();
    }

    public Product addProduct(Product product){
        return repository.save(product);
    }
    public Product findById(Long id){
        return repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    public void deleteProduct(Long id){
        findById(id);  //throws 404 if it's not there
        repository.delete(id);
    }

    public List<Product> findByName(String name){
        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }

    public List<String> getAllSummaries(){

        List<String> summaries = new ArrayList<>();

        for (Product product: repository.findAll()){
            summaries.add(product.getSummery());
        }
        return summaries;
    }
}
