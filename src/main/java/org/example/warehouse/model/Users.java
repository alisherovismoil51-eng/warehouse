package org.example.warehouse.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "users")
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)

    private UUID id;
    private String firstname;
    private String lastname;
    @Column(nullable = false , unique = true)
    private String phonenumber;
    private String code;
    private String password;
    private  Boolean active;

}
