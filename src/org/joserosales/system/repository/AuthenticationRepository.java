package org.joserosales.system.repository;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.joserosales.system.config.ConexionDB;
import org.joserosales.system.model.User;
import org.joserosales.system.service.UserService;

public class AuthenticationRepository implements AuthenticationInterface {
    private CallableStatement callSP;
    private ConexionDB conexionDB = ConexionDB.getInstanciaConexionDB();

    @Override
    public User login(String email, String password) {
        User user = null;
        try {
            callSP = conexionDB.getConnectionDB().prepareCall("{call sp_find_user_by_email(?)}");
            callSP.setString(1, email);
            ResultSet rs = callSP.executeQuery();

            if (rs.next()) {
                String storedHash = rs.getString("password"); // Contraseña hasheada guardada en la BD

                // Antes no se validaba el password: cualquier contraseña pasaba si el email existía
                if (UserService.verifyPassword(password, storedHash)) {
                    user = new User();
                    user.setIdUser(rs.getString("id_user"));
                    user.setEmial(rs.getString("email"));
                    user.setPassword(storedHash);
                    user.setName(rs.getString("name"));
                    user.setUser(rs.getString("user"));
                }
            }
            rs.close();
            callSP.close();
        } catch (SQLException e) {
            System.out.println("Error en AuthenticationRepository: " + e.getMessage());
        }
        return user;
    }
}