/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemarolesypermisosg.logica;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

/**
 *
 * @author massi
 */
@Entity
public class Rol implements Serializable {
    @Id
  //  @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String nameRol;
    private String description;
    @OneToMany(mappedBy = "anRol")
    private List<User> userList;

    public Rol() {
    }

    public Rol(int id, String nameRol, String description, List<User> userList) {
        this.id = id;
        this.nameRol = nameRol;
        this.description = description;
        this.userList = userList;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNameRol() {
        return nameRol;
    }

    public void setNameRol(String nameRol) {
        this.nameRol = nameRol;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<User> getUserList() {
        return userList;
    }

    public void setUserList(List<User> userList) {
        this.userList = userList;
    }

   
    
}
