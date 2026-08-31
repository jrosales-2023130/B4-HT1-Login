package org.joserosales.system.repository;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.joserosales.system.config.ConexionDB;
import org.joserosales.system.model.User;

public class AuthenticationRepository implements AuthenticationInterface {
    private CallableStatement callSP;
    private ConexionDB conexionDB = ConexionDB.getInstanciaConexionDB();

    @Override
    public User login(String email, String password) {
        User user = null;
        try {
            // Asegúrate de cambiar "sp_login_user" por el nombre de tu Stored Procedure de login en MySQL si se llama diferente
            callSP = conexionDB.getConnectionDB().prepareCall("{call sp_login_user(?)}");
            callSP.setString(1, email);
            ResultSet rs = callSP.executeQuery();
            
            if (rs.next()) {
                user = new User();
                user.setEmial(rs.getString("email"));
                user.setPassword(rs.getString("password")); // Aquí viene la contraseña hasheada de la BD
                user.setName(rs.getString("name"));
                user.setUser(rs.getString("user"));
            }
            rs.close();
            callSP.close();
        } catch (SQLException e) {
            System.out.println("Error en AuthenticationRepository: " + e.getMessage());
        }
        return user;
    }
}