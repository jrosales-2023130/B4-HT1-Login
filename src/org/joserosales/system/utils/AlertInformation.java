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
     * @param tipoAlerta Tipo de alerta ("INFORMATION", "WARNING", "ERROR", "CONFIRMATION")
     * @param titulo El título de la ventana de la alerta
     * @param encabezado El texto de encabezado
     * @param mensaje El mensaje o contenido principal de la alerta
     */
    public void viewAlert(String tipoAlerta, String titulo, String encabezado, String mensaje) {

        AlertType tipo;

        // Compara el tipo de alerta de forma segura ignorando mayúsculas/minúsculas
        switch (tipoAlerta.toUpperCase()) {
            case "INFORMATION":
            case "INFO":
            case "EXITO":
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
                tipo = AlertType.INFORMATION;
                break;
        }

        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(encabezado);
        alert.setContentText(mensaje);
        
        // Muestra la alerta y pausa la ejecución hasta que el usuario la cierre (con OK o con la X)
        alert.showAndWait();
    }
}