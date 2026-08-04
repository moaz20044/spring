package com.example.first_all.prod;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class prod_service {
final prod_repo repo;


    prod_service(prod_repo repo) {
        this.repo = repo;
        
    }
     


    public  Product create_product( Product pro){

return repo.save(pro);

    }
     public   List <Product> get_product(){

return repo.findAll();

    }
     public Product  get_one_Product( int id){

return repo.findById(id).orElseThrow();

    }


    public void delte_product ( int id   ){
     if ( repo.findById(id).isPresent()) {
           repo.deleteById(id);

         
     } else {
throw new RuntimeException("Product not found");     }

    }
    

}
