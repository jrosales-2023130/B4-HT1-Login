package org.joserosales.system.repository;

import org.joserosales.system.model.User;

public interface UserInterface {

    void create(User user);

    User findByEmail(String email);
}
