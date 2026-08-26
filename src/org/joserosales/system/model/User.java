package org.joserosales.system.model;

public class User {

    private String idUser;
    private String emial;
    private String name;
    private String lastname;
    private String password;
    private String user;

    //Constructores
    public User() {

    }

    public User(String idUser, String emial, String name, String lastname, String password, String user) {
        this.idUser = idUser;
        this.emial = emial;
        this.name = name;
        this.lastname = lastname;
        this.password = password;
        this.user = user;
    }

    public User(String password, String emial, String name, String lastname, String user) {
        this.password = password;
        this.emial = emial;
        this.name = name;
        this.lastname = lastname;
        this.user = user;
    }

    public String getIdUser() {
        return idUser;
    }

    public void getIdUser(String idUser) {
        this.idUser = idUser;
    }

    public String getEmial() {
        return emial;
    }

    public void setEmial(String emial) {
        this.emial = emial;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

}
