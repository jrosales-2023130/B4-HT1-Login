package org.joserosales.system.utils;

import org.joserosales.system.model.User;

/**
 * Guarda el usuario que inició sesión para que otras vistas (como el
 * Dashboard) puedan consultarlo. Sigue el mismo patrón Singleton que
 * ConexionDB y SceneManager.
 */
public class Session {

    private static Session instanciaSession;
    private User currentUser;

    private Session() {
    }

    public static Session getInstanciaSession() {
        if (instanciaSession == null) {
            instanciaSession = new Session();
        }
        return instanciaSession;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    public void clear() {
        this.currentUser = null;
    }
}
