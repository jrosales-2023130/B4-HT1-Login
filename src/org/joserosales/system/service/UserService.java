package org.joserosales.system.service;

import org.joserosales.system.model.User;
import org.joserosales.system.repository.UserRepository;
import org.joserosales.system.utils.AlertInformation;
import org.joserosales.system.utils.Validations;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.util.Base64;

public class UserService {

    private Validations validate = new Validations();
    private AlertInformation alertInfo = new AlertInformation();
    private UserRepository userRepo = new UserRepository();

    public static String hashPassword(String password) throws Exception {
        int iterations = 65536;
        int keyLength = 256;

        // Generar una sal aleatoria
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);

        // Aplicar el algoritmo
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, iterations, keyLength);
        SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] hash = skf.generateSecret(spec).getEncoded();

        // Combinar sal y hash para guardarlos juntos en la BD (separados por formato)
        return iterations + ":" + Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(hash);
    }

    public UserStatus createUser(String user, String name, String lastName,
            String email, String password) {

        if (validate.emptyText(user) == true
                || validate.emptyText(name) == true
                || validate.emptyText(lastName) == true
                || validate.emptyText(email) == true
                || validate.emptyText(password) == true) {

            alertInfo.viewAlert("ERROR", "ERROR DE CAMPOS VACIOS",
                    "ERROR DE CAMPO",
                    "DEJO CAMPOS VACIOS DEL FORMULARIO");
            return UserStatus.FIELDS_EMPTY;
        }

        try {
            // Encriptamos la contraseña antes de crear el objeto User
            String hashedPassword = hashPassword(password);

            User newUser = new User(hashedPassword, email, name, lastName, user);
            userRepo.create(newUser);
            return UserStatus.USER_CREATED;
        } catch (Exception e) {
            return UserStatus.ERROR_USER_CREATE;
        }
    }
}
