package com.example.first_all.user;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class user_service {

    private final UserRepo userRepository;

    user_service(UserRepo userRepository) {
        this.userRepository = userRepository;
    }

    public user create(user user){
        return userRepository.save(user);
    }

    public user getById(int id){
        return userRepository.findById(id)
                .orElseThrow();
    }

    public List<user> getAll(){
        return userRepository.findAll();
    }
    public void DelteById(int id){
        userRepository.deleteById(id);
    }

}

