/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemarolesypermisosg.logica;

import com.mycompany.sistemarolesypermisosg.Persistencia.ControladoraPersistencia;
import java.util.List;

/**
 *
 * @author massi
 */
public class Controladora {
    ControladoraPersistencia controlPersis = new ControladoraPersistencia();

    public User validar(String name, String password) {
        
       User usr = null; 
       List<User> listaUsuarios = controlPersis.traerUsuarios();
       
       for(User u : listaUsuarios){
           if(u.getUserName().equals(name)){
               if(u.getUserPass().equals(password)){
                   usr = u;
                   return usr;
                   
               }else{
               return usr;
               }
           }
       }
       return usr;
    }

    public String validarRol(String name) {
        return "";
    }

    public List<User> traerUsuarios() {
        return controlPersis.traerUsuarios();
    }

    public List<Rol> traerRoles() {
        return controlPersis.traerRoles();
    }

    public void crearUsuario(String name, String pass, String rolRecibido) {
        User usr = new User();
        
        usr.setUserName(name);
        usr.setUserPass(pass);
        Rol rolEncontrado = new Rol();
        
        rolEncontrado = this.traerRol(rolRecibido);
        if(rolEncontrado != null){
            usr.setAnRol(rolEncontrado);
        }
        //para poder agregar un nuevo usuario despues de hacerlo de forma manual desde la BD
        int id = this.buscarUltimaIdUsuarios();
        usr.setId(id + 1);
        controlPersis.crearUsuario(usr);
    }

    private Rol traerRol(String rolRecibido) {
       List<Rol> listaRoles = controlPersis.traerRoles();
       for(Rol rol : listaRoles){
           if(rol.getNameRol().equals(rolRecibido)){
               return rol;
           }
       }
       return null;
    }

    private int buscarUltimaIdUsuarios() {
        List<User> listaUsuarios = this.traerUsuarios();
        User usr = listaUsuarios.get(listaUsuarios.size()-1);
        return usr.getId();
    }

    public void borrarUsuario(int idUsuario) {
        controlPersis.borrarUsuario(idUsuario);
    }

    public User traerUsuario(int idUsuario) {
        return controlPersis.traerUsuario(idUsuario);
    }

    public void editarUsuario(User usr, String name, String pass, String rolRecibido) {
        usr.setUserName(name);
        usr.setUserPass(pass);
        Rol rolEncontrado = new Rol();
        rolEncontrado = this.traerRol(rolRecibido);
        if(rolEncontrado != null){
            usr.setAnRol(rolEncontrado);
        }
        controlPersis.editarUsuario(usr);
    }

    

    
}
