package org.joserosales.system.repository;

import java.sql.CallableStatement;
import org.joserosales.system.config.ConexionDB;
import org.joserosales.system.model.User;

public class UserRepository
        implements UserInterface {

    //CallableStatement
    private CallableStatement callSP;
    //ConexionDB
    private ConexionDB conexionDB
            = ConexionDB.getInstanciaConexionDB();

    @Override
    public void create(User user) {
        try {
            callSP = conexionDB.getConnectionDB().prepareCall("{call sp_create_users ( ?,?,?,?,?,? ) }");
            callSP.setString(1, user.getName());
            callSP.setString(2, user.getLastname());
            callSP.setString(3, user.getEmial());
            callSP.setString(4, user.getUser());
            callSP.setString(5, user.getPassword());

            callSP.execute();

            callSP.close();

        } catch (Exception e) {

        }
    }

}
