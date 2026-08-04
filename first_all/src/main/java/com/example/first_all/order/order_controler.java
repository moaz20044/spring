package com.example.first_all.order;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/order")
public class order_controler {
final order_Service order_Service;

    order_controler(order_Service order_Service) {
        this.order_Service = order_Service;
    }


    @PostMapping("/createorder")
    public  orders create_order(@RequestBody  CreateOrderRequest order){

return order_Service.createorder(order);
    }
       @DeleteMapping("/deleteorderby/{id}")
        public  void delte_order( @PathVariable int id){

 order_Service.delete_order(id);
    }
      @PutMapping("/edit_item/{id}/{itmes}")
        public  void edit_order( @PathVariable int id,@RequestBody OrderItemRequest order,@PathVariable int itmes){

 order_Service.edit_item(id,order,itmes);
    }
  @PutMapping("/edit_qununntiy/{id}/{itmes}")
        public  void edit_qununntiy( @PathVariable int id,@RequestBody OrderItemRequest order,@PathVariable int itmes){

 order_Service.edit_qununntiy(id, order, itmes);
    }



    

}


