package com.example.first_all.order;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<orders, Integer> {

}
