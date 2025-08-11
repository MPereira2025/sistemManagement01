/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemarolesypermisosg.logica;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

/**
 *
 * @author massi
 */
@Entity
public class User implements Serializable {
    @Id
   // @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
    private String userName;
    private String userPass;
    @ManyToOne
    @JoinColumn(name= "fk_rol")
    private Rol anRol;

    public User() {
    }

    public User(int id, String userName, String userPass, Rol anRol) {
        this.id = id;
        this.userName = userName;
        this.userPass = userPass;
        this.anRol = anRol;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserPass() {
        return userPass;
    }

    public void setUserPass(String userPass) {
        this.userPass = userPass;
    }

    public Rol getAnRol() {
        return anRol;
    }

    public void setAnRol(Rol anRol) {
        this.anRol = anRol;
    }
    
}
