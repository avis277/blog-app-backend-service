package com.springboot.blog.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Data
@Entity
@Table(name = "users",uniqueConstraints = {@UniqueConstraint(columnNames = {"username"}),
                                            @UniqueConstraint(columnNames = {"email"})
})
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String username;        //making username and email as unique keys
    private String email;
    private String password;

    @ManyToMany(fetch = FetchType.EAGER,cascade = CascadeType.ALL)                   //EAGER becoz whenver we are going to retrieve user entity we want its roles as well, cascade all means whenever parent perform update,delete child will follows same
    @JoinTable(name="user_roles",                                                   //to join two tables and create a third join table
        joinColumns = @JoinColumn(name="user_id",referencedColumnName = "id"),          //the foriegn key in user_roles table will be user_id and we are reffereing it to id of user table
            inverseJoinColumns = @JoinColumn(name="role_id",referencedColumnName = "id"))       //this is for roles table
    private Set<Role> roles;
}
