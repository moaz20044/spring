package com.example.first_all.order;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.first_all.prod.Product;
import com.example.first_all.prod.prod_repo;
import com.example.first_all.user.UserRepo;
import com.example.first_all.user.user;
@Service
public class order_Service {
 final UserRepo userRepo;
 final    OrderRepository orderRepository;
final order_item_repo order_item_repo;
final prod_repo prod_repo;
    order_Service(prod_repo prod_repo,UserRepo userRepo,OrderRepository orderRepository,order_item_repo order_item_repo) {
        this.prod_repo = prod_repo;
        this.userRepo=userRepo;
        this.orderRepository=orderRepository;
        this.order_item_repo=order_item_repo;
    }



public orders createorder(CreateOrderRequest request) {
    user user = userRepo.findById(request.getUserId())
            .orElseThrow();
    orders order = new orders();
    order.setUser(user);
    List<OrderItem> orderItems = new ArrayList<>();
    for (OrderItemRequest itemRequest : request.getItems()) {

        Product product = prod_repo
                .findById(itemRequest.getProductId())
                .orElseThrow();
                
        OrderItem item = new OrderItem();
        item.setProduct(product);
        item.setQunttity(itemRequest.getQuantity());
        item.setOrder(order);
        orderItems.add(item);    }

    order.setItems(orderItems);
    return orderRepository.save(order);
}

public void delete_order(int id ){
    orderRepository.deleteById(id);

}
public OrderItem edit_item(Integer  id,OrderItemRequest request,int items){

orders order=orderRepository.findById(id).orElseThrow();
OrderItem orderItem =order_item_repo.findById(items).orElseThrow();
Product pro =prod_repo.findById(request.getProductId()).orElseThrow();
if(order.getId()==orderItem.getOrder().getId())
{
orderItem.setProduct(pro);
orderItem.setQunttity(request.getQuantity());

}
else
    throw new RuntimeException("not found");
return  order_item_repo.save(orderItem);
}

public void delete_item(int  id, int items){

    orders order =orderRepository.findById(id).orElseThrow();
    OrderItem item =order_item_repo.findById(items).orElseThrow();
    if(order.getId()==item.getOrder().getId())
    {
order_item_repo.delete(item);



    }
else
    throw new RuntimeException("eroor");

}


public orders edit_qununntiy(int  id,OrderItemRequest request,int items){

orders order=orderRepository.findById(id).orElseThrow();
OrderItem orderItem =order_item_repo.findById(items).orElseThrow();
if(order.getId()==orderItem.getOrder().getId())
{
orderItem.setQunttity(request.getQuantity());
if(orderItem.getQunttity()==0)
    order_item_repo.deleteById(items);
else
    orderItem.setOrder(order);}
    

else
throw new RuntimeException("not found");

return orderRepository.save(order); 


}}


