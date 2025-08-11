/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemarolesypermisosg.Persistencia;

import com.mycompany.sistemarolesypermisosg.Persistencia.exceptions.NonexistentEntityException;
import com.mycompany.sistemarolesypermisosg.logica.Rol;
import com.mycompany.sistemarolesypermisosg.logica.User;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author massi
 */
public class ControladoraPersistencia {
    UserJpaController userJpa = new UserJpaController();
    RolJpaController rolJpa = new RolJpaController();

    public List<User> traerUsuarios() {
        return userJpa.findUserEntities();
    }

    public List<Rol> traerRoles() {
        //SELECT * FROM roles
        return rolJpa.findRolEntities();
    }

    public void crearUsuario(User usr) {
        userJpa.create(usr);
    }

    public void borrarUsuario(int idUsuario) {
        try {
            userJpa.destroy(idUsuario);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public User traerUsuario(int idUsuario) {
        return userJpa.findUser(idUsuario);
    }

    public void editarUsuario(User usr) {
        try {
            userJpa.edit(usr);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
