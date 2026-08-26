package org.joserosales.system.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import org.joserosales.system.service.UserService;
import org.joserosales.system.service.UserStatus;
import org.joserosales.system.utils.AlertInformation;
import org.joserosales.system.utils.Validations;
import org.joserosales.system.utils.ViewFactory;

public class RegisterUserController implements Initializable {

    @FXML
    private TextField txtUser;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtLastName;
    @FXML
    private TextField txtEmail;
    @FXML
    private PasswordField pwdPassword;
    @FXML
    private PasswordField pwdConfirmPassword;

    private Validations validate = new Validations();
    private AlertInformation alertInfo = new AlertInformation();
    private UserService UserService = new UserService();

    @Override
    public void initialize(URL url, ResourceBundle rb) {

    }

    @FXML
    public void onCancelUser(MouseEvent event) {
        ViewFactory viewFacto = new ViewFactory();
        viewFacto.viewRegister();
    }

    @FXML
    public void onCreateUser(MouseEvent event) {
        boolean isValidEmail = validate.validateEmail(txtEmail.getText().trim());

        if (!isValidEmail) {
            alertInfo.viewAlert(
                    "ERROR",
                    "Error de validación",
                    "Email inválido",
                    "Has ingresado un email incorrecto."
            );
            return; // CORREGIDO: Agregado para detener la ejecución si hay error
        }

        String user, name, lastName, email, password, confirmPassword;
        user = txtUser.getText().trim();
        name = txtName.getText().trim();
        lastName = txtLastName.getText().trim();
        email = txtEmail.getText().trim();
        password = pwdPassword.getText().trim();
        confirmPassword = pwdConfirmPassword.getText().trim();

        if (validate.emptyText(user) == true
                || validate.emptyText(name) == true
                || validate.emptyText(lastName) == true
                || validate.emptyText(email) == true
                || validate.emptyText(password) == true
                || validate.emptyText(confirmPassword) == true) {

            alertInfo.viewAlert("ERROR", "ERROR DE CAMPOS VACIOS",
                    "ERROR DE CAMPO",
                    "DEJO CAMPOS VACIOS DEL FORMULARIO");
            return;
        }

        // Longitud del texto 
        // name varchar(50) not null check( length (name)<= 50),
        // lastname varchar(50) not null check (length(lastname)<=50),
        // email varchar(25) not null check (length (email)<=25),
        // user varchar (25) 
        // password varchar (35) 
        String msgField = "";

        if (validate.validateLengthText(user, 25) == false) {
            msgField = "El campo USUARIO es mayor a 25 caracteres";
        }
        if (validate.validateLengthText(name, 50) == false) {
            msgField = "El campo NOMBRES es mayor a 50 caracteres";

        }
        if (validate.validateLengthText(lastName, 50) == false) {
            msgField = "El campo APELLIDOS es mayor a 50 caracteres";

        }
        if (validate.validateLengthText(email, 25) == false) {
            msgField = "El campo EMAIL es mayor a 25 caracteres";

        }
        if (validate.validateLengthText(password, 35) == false) {
            msgField = "El campo CONTRASENIA es mayor a 35 caracteres";

        }
        if (msgField.isEmpty() == false) {
            alertInfo.viewAlert("ERROR", "ERROR DE CAMPO", "ERROR", msgField);
            return;
        }
        if (validate.equalsText(password, confirmPassword) == false) {
            alertInfo.viewAlert("ERROR", "ERROR DE CONTRASENIA", "ERROR", "SUS CONTRASENiAS NO COINCIDEN");
            return;
        }
        UserStatus status
                = UserService.createUser(user, name, lastName, email, password);
        switch (status) {
            case UserStatus.ERROR_USER_CREATE ->
                System.out.println("Error al crear un ctrl");
            case UserStatus.USER_CREATED ->
                System.out.println("Si se creo el usuario");
            case UserStatus.FIELDS_EMPTY ->
                System.out.println("Los campos no estan vacios");
            case UserStatus.VALUE_LENGTH_INVALID ->
                System.out.println("Validar longitud con exito");
            default ->
                System.out.println("Error desconocido");

        }
    }

}
