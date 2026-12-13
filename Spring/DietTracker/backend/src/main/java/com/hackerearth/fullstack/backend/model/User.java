package com.hackerearth.fullstack.backend.model;


import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import java.io.Serializable;

@Entity
@Table(name="users")
public class User implements Serializable {

    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column
    @Id
    private long id;

    @Column
    @NotBlank
    private String userName;

    @Column
    @JsonIgnore
    @NotBlank
    private String password;

    @Column
    private String email;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }




    @Override
    public String toString() {
        return "User{" +
                ", name='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", emailId='" + email + '\'' +
                '}';
    }
}
