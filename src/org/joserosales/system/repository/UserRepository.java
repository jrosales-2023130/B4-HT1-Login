package org.joserosales.system.repository;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.joserosales.system.config.ConexionDB;
import org.joserosales.system.model.User;

public class UserRepository
        implements UserInterface {

    //CallableStatement
    private CallableStatement callSP;
    //ConexionDB
    private ConexionDB conexionDB
            = ConexionDB.getInstanciaConexionDB();

    public UserRepository() {
    }

    @Override
    public void create(User user) {
        try {
            callSP = conexionDB.getConnectionDB()
                    .prepareCall("{call sp_create_users ( ?,?,?,?,? ) }");
            callSP.setString(1, user.getName());
            callSP.setString(2, user.getLastname());
            callSP.setString(3, user.getEmial());
            callSP.setString(4, user.getUser());
            callSP.setString(5, user.getPassword());

            callSP.execute();

            callSP.close();  //Liberar los recursos usados

        } catch (SQLException e) {
            System.out.println("Error al crear el usuario");
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public User findByEmail(String email) {
        User user = null;
        try {
            callSP = conexionDB.getConnectionDB()
                    .prepareCall("{call sp_find_user_by_email(?)}");
            callSP.setString(1, email);

            ResultSet rs = callSP.executeQuery();
            if (rs.next()) {
                user = new User();
                user.setIdUser(rs.getString("id_user"));
                user.setName(rs.getString("name"));
                user.setLastname(rs.getString("lastname"));
                user.setEmial(rs.getString("email"));
                user.setUser(rs.getString("user"));
                user.setPassword(rs.getString("password"));
            }
            rs.close();
            callSP.close();

        } catch (SQLException e) {
            System.out.println("Error al buscar el usuario por email");
            System.out.println(e.getMessage());
        }
        return user;
    }

}
