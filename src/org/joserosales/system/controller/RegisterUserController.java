package org.joserosales.system.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.application.Platform;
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

    @FXML private TextField txtUser;
    @FXML private TextField txtName;
    @FXML private TextField txtLastName;
    @FXML private TextField txtEmail;
    @FXML private PasswordField pwdPassword;
    @FXML private PasswordField pwdConfirmPassword;

    private Validations validate = new Validations();
    private AlertInformation alertInfo = new AlertInformation();
    private UserService userService = new UserService();
    private ViewFactory viewFactory = new ViewFactory();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    @FXML
    public void onCancelUser(MouseEvent event) {
        viewFactory.viewLogin();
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
            return;
        }

        String user, name, lastName, email, password, confirmPassword;
        user = txtUser.getText().trim();
        name = txtName.getText().trim();
        lastName = txtLastName.getText().trim();
        email = txtEmail.getText().trim();
        password = pwdPassword.getText().trim();
        confirmPassword = pwdConfirmPassword.getText().trim();

        if (validate.emptyText(user)
                || validate.emptyText(name)
                || validate.emptyText(lastName)
                || validate.emptyText(email)
                || validate.emptyText(password)
                || validate.emptyText(confirmPassword)) {

            alertInfo.viewAlert("ERROR", "ERROR DE CAMPOS VACIOS",
                    "ERROR DE CAMPO",
                    "DEJO CAMPOS VACIOS DEL FORMULARIO");
            return;
        }

        String msgField = "";

        if (!validate.validateLengthText(user, 25)) {
            msgField = "El campo USUARIO es mayor a 25 caracteres";
        }
        if (!validate.validateLengthText(name, 50)) {
            msgField = "El campo NOMBRES es mayor a 50 caracteres";
        }
        if (!validate.validateLengthText(lastName, 50)) {
            msgField = "El campo APELLIDOS es mayor a 50 caracteres";
        }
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
        if (!validate.equalsText(password, confirmPassword)) {
            alertInfo.viewAlert("ERROR", "ERROR DE CONTRASENIA", "ERROR", "SUS CONTRASENIAS NO COINCIDEN");
            return;
        }

        UserStatus status = userService.createUser(user, name, lastName, email, password);
        
        switch (status) {
            case UserStatus.ERROR_USER_CREATE -> {
                System.out.println("Error al crear usuario");
            }
            case UserStatus.USER_CREATED -> {
                // Muestra la alerta nativa y espera a que el usuario cierre (con OK o X)
                alertInfo.viewAlert("EXITO", "Cuenta creada", "Registro exitoso", "Ahora puede iniciar sesion");
                
                // Carga el login de forma segura en el siguiente ciclo del hilo de JavaFX
                Platform.runLater(() -> {
                    ViewFactory viewFacto = new ViewFactory();
                    viewFacto.viewLogin();
                });
            }
            case UserStatus.FIELDS_EMPTY -> {
                System.out.println("Los campos estan vacios");
            }
            case UserStatus.VALUE_LENGTH_INVALID -> {
                System.out.println("Validar longitud con exito");
            }
            default -> {
                System.out.println("Error desconocido");
            }
        }
    }
}