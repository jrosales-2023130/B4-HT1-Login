package org.joserosales.system.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import org.joserosales.system.service.AuthenticationService;
import org.joserosales.system.service.AuthenticationStatus;
import static org.joserosales.system.service.AuthenticationStatus.LOGIN_SUCCESS;
import static org.joserosales.system.service.AuthenticationStatus.NOT_EXIST_USER;
import org.joserosales.system.utils.AlertInformation;
import org.joserosales.system.utils.Session;
import org.joserosales.system.utils.Validations;
import org.joserosales.system.utils.ViewFactory;

public class LoginController implements Initializable {

    @FXML private TextField txtEmail;
    @FXML private PasswordField pwdPassword;

    private Validations validate = new Validations();
    private AlertInformation alertInfo = new AlertInformation();
    private AuthenticationService authService = new AuthenticationService();
    private ViewFactory viewFactory = new ViewFactory();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    @FXML
    public void onLogin(MouseEvent event) {
        String email = txtEmail.getText().trim();
        String password = pwdPassword.getText().trim();

        // 1. Validar correo inválido (igual que en registro)
        if (!validate.validateEmail(email)) {
            alertInfo.viewAlert("ERROR", "Error de validación", "Email inválido", "Has ingresado un email incorrecto.");
            return;
        }

        // 2. Validar campos vacíos (igual que en registro)
        if (validate.emptyText(email) || validate.emptyText(password)) {
            alertInfo.viewAlert("ERROR", "ERROR DE CAMPOS VACIOS", "ERROR DE CAMPO", "DEJO CAMPOS VACIOS DEL FORMULARIO");
            return;
        }

        // 3. Validar longitudes máximas permitidas por tu BD
        String msgField = "";
        if (!validate.validateLengthText(email, 25)) {
            msgField = "El campo EMAIL es mayor a 25 caracteres";
        }
        if (!validate.validateLengthText(password, 35)) {
            msgField = "El campo CONTRASENIA es mayor a 35 caracteres";
        }
        if (!msgField.isEmpty()) {
            alertInfo.viewAlert("ERROR", "ERROR DE CAMPO", "ERROR", msgField);
            return;
        }

        // 4. Si pasa todas las validaciones, procedemos a autenticar
        AuthenticationStatus status = authService.authenticate(email, password);

        switch (status) {
            case NOT_EXIST_USER -> {
                alertInfo.viewAlert("ADVERTENCIA", "Usuario no encontrado", 
                    "Cuenta inexistente", "No existe una cuenta con este correo. Debe registrarse.");
                viewFactory.viewRegister();
            }
            case LOGIN_SUCCESS -> {
                // Guardamos al usuario logueado para que el Dashboard pueda mostrarlo
                Session.getInstanciaSession().setCurrentUser(authService.getAuthenticatedUser());
                viewFactory.viewDashboard();
            }
            default -> {
                alertInfo.viewAlert("ERROR", "Error de acceso", 
                    "Credenciales incorrectas", "Verifique sus datos.");
            }
        }
    }

    @FXML
    public void onRegister(MouseEvent event) {
        viewFactory.viewRegister();
    }
}