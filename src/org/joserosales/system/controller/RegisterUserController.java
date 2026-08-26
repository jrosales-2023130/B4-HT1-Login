package org.joserosales.system.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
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
            return; // CORREGIDO: Movido DENTRO del if para que solo detenga si hay error
        }

        // Longitud del texto 
        // name varchar(50) not null check( length (name)<= 50),
        // lastname varchar(50) not null check (length(lastname)<=50),
        // email varchar(25) not null check (length (email)<=25),
        // user varchar (25) not null check (length (user) <= 25),
        // password varchar (35) not null check ( length(password)<= 35),

        if (validate.validateLengthText(user, 25) || 
            validate.validateLengthText(name, 50) || 
            validate.validateLengthText(lastName, 50) || 
            validate.validateLengthText(email, 25) ||      // CORREGIDO: Cambiado de 50 a 25 (según tu SQL)
            validate.validateLengthText(password, 35)) {   // CORREGIDO: Cambiado de 50 a 35 (según tu SQL)
            
            // Opcional: Podrías agregar una alerta aquí para avisar al usuario del error de longitud
            return;
        }
        
        // Si llega hasta aquí, todo está correcto y puedes proceder a guardar
    }
}