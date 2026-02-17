package org.example.warehouse.service;

import org.example.warehouse.dto.UserDto;
import org.example.warehouse.model.Result;
import org.example.warehouse.model.Users;
import org.example.warehouse.repository.UserRepo;
import org.hibernate.engine.spi.Resolution;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Userservise {


    private  final UserRepo userRepo;

    public Userservise(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public List<Users> getAll(){
        List<Users> list = userRepo.findAll();
        return list;
    }

    // create
    public Result createUser(UserDto userDto) {

        boolean existsedByPhonenumber = userRepo.existsAllByPhonenumber(userDto.getPhonenumber());

        if (existsedByPhonenumber) {
            return new Result("Allaqachon mavjud", false);
        }

        Users users = new Users();
        users.setFirstname(userDto.getFirstname());
        users.setLastname(userDto.getLastname());
        users.setPhonenumber(userDto.getPhonenumber());
        users.setCode(userDto.getCode());
        users.setPassword(userDto.getPassword());

        userRepo.save(users);

        return new Result("Saqlandi", true);
    }
}
