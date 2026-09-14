package org.joserosales.system.service;

import org.joserosales.system.model.User;
import org.joserosales.system.repository.AuthenticationRepository;

public class AuthenticationService {
    private AuthenticationRepository authRepo = new AuthenticationRepository();
    private UserService userService = new UserService();
    private User authenticatedUser;

    public AuthenticationStatus authenticate(String email, String password) {
        // 1. Primero le pedimos al UserService que busque el usuario y valide si existe
        User existingUser = userService.findUserByEmail(email);
        if (existingUser == null) {
            return AuthenticationStatus.NOT_EXIST_USER;
        }

        // 2. Si existe, ahora sí intentamos el login (aquí se valida la contraseña contra el hash)
        User result = authRepo.login(email, password);
        if (result == null) {
            return AuthenticationStatus.INVALID_CREDENTIALS;
        }

        this.authenticatedUser = result;
        return AuthenticationStatus.LOGIN_SUCCESS;
    }

    /**
     * Devuelve el usuario del último login exitoso, para poder mostrarlo
     * en el Dashboard.
     */
    public User getAuthenticatedUser() {
        return authenticatedUser;
    }
}