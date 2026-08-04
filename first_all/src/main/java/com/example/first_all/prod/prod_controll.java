package com.example.first_all.prod;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/products")
public class prod_controll {

    final prod_service prod_service;

 prod_controll( prod_service prod_service) {
  this.prod_service=prod_service;
}


@PostMapping("/saveproduct")
public Product createproduct(@RequestBody Product pro){

return prod_service.create_product(pro);


}


@GetMapping("/getproducts")
public List<Product>  get_products( ){
return prod_service.get_product();

}
@DeleteMapping("/delete_prod/{id}")
 public void   delete_one_Product(@PathVariable int id ){
                
  prod_service.delte_product(id);
  
 
}


 @GetMapping("/getproduct/{id}")
 public Product  Get_one_Product(@PathVariable int id){

return  prod_service.get_one_Product(id);

}


}
