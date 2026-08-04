package com.example.first_all.user;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class user_contorl {
  final user_service user_service ;
  final auth_service auth;


 user_contorl(user_service user_service ,auth_service auth) {
  this.user_service = user_service;
  this.auth=auth;}


@PostMapping("/saveuser")
public user_response create_user(@RequestBody RegisterRequest rq){

 return  auth.register(rq);

}


@GetMapping("/getuser")
public List<user>  get_user( ){
return user_service.getAll();

}
@DeleteMapping("deleteuser/{id}")
public void   delete_one_user(@PathVariable int id ){
                
  user_service.DelteById(id);
  

}


@GetMapping("/GetOneUser/{id}")
public user  Get_one_user(@PathVariable int id){

return  user_service.getById(id);

}








  

}
