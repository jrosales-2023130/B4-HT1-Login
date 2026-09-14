package org.joserosales.system.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import org.joserosales.system.model.User;
import org.joserosales.system.utils.Session;

public class DashboardController implements Initializable {

    @FXML private Label lblUser;
    @FXML private Label lblWelcome;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        User currentUser = Session.getInstanciaSession().getCurrentUser();

        if (currentUser != null) {
            lblUser.setText(currentUser.getUser());
            lblWelcome.setText("¡Bienvenido de nuevo, " + currentUser.getName() + "!");
        } else {
            // Por si alguien abre el Dashboard sin haber iniciado sesión
            lblUser.setText("Invitado");
            lblWelcome.setText("¡Bienvenido!");
        }
    }

    @FXML
    public void onClose() {
        Platform.exit();
    }
}
