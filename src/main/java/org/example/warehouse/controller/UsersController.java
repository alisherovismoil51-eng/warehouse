package org.example.warehouse.controller;

import org.apache.catalina.User;
import org.example.warehouse.dto.UserDto;
import org.example.warehouse.model.Result;
import org.example.warehouse.model.Users;
import org.example.warehouse.service.Userservise;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UsersController {

    private final Userservise userservise;

    public UsersController(Userservise userservise) {
        this.userservise = userservise;
    }

    // create
    @PostMapping
    public Result add(@RequestBody UserDto userDto){
        Result user = userservise.createUser(userDto);
        return user;

    }

    @GetMapping("/all")
    public List<Users> all(){
        List<Users> list = userservise.getAll();
        return list;
    }

}
