package org.example.warehouse.repository;


import org.example.warehouse.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository <Users, Long >{

    boolean existsAllByPhonenumber(String phonenumber);

}

