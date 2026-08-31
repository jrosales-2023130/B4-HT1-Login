package org.joserosales.system.repository;

import org.joserosales.system.model.User;

public interface AuthenticationInterface {
    User login(String email, String password);
}