package org.joserosales.system.utils;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class AlertInformation {

    /**
     * Constructor vacío público
     */
    public AlertInformation() {
    }

    /**
     * Muestra una ventana de alerta de JavaFX.
     *
     * @param tipoAlerta Código numérico que indica el tipo de alerta (1:
     * INFORMATION, 2: WARNING, 3: ERROR, 4: CONFIRMATION)
     * @param titulo El título de la ventana de la alerta
     * @param encabezado El texto de encabezado (puede ser null para no
     * mostrarlo)
     * @param mensaje El mensaje o contenido principal de la alerta
     */
    public void viewAlert(String tipoAlerta, String titulo, String encabezado, String mensaje) {

        AlertType tipo;

        // El switch ahora compara Strings
        switch (tipoAlerta.toUpperCase()) {
            case "INFORMATION":
            case "INFO":
                tipo = AlertType.INFORMATION;
                break;
            case "WARNING":
            case "ADVERTENCIA":
                tipo = AlertType.WARNING;
                break;
            case "ERROR":
                tipo = AlertType.ERROR;
                break;
            case "CONFIRMATION":
            case "CONFIRMACION":
                tipo = AlertType.CONFIRMATION;
                break;
            default:
                tipo = AlertType.NONE;
                break;
        }

        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(encabezado);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
