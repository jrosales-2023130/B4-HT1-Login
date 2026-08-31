package org.joserosales.system.service;

import org.joserosales.system.model.User;
import org.joserosales.system.repository.AuthenticationRepository;

public class AuthenticationService {
    private AuthenticationRepository authRepo = new AuthenticationRepository();

    public AuthenticationStatus authenticate(String email, String password) {
        // Buscamos al usuario en la base de datos a través del repositorio
        User user = authRepo.login(email, password);
        
        // Si no encuentra el correo, regresa el estado que pidió tu profesor
        if (user == null) {
            return AuthenticationStatus.NOT_EXIST_USER;
        }
        
        // Si el usuario existe, validamos el éxito del login
        // (Nota: Si ya guardaste las contraseñas con el hash de UserService, puedes validar el hash aquí o dejarlo directo si solo valida existencia)
        return AuthenticationStatus.LOGIN_SUCCESS;
    }
}