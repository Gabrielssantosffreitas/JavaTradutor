package com.gabriel.elegantwriter;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class Views {
	public static void AlertInformation(String titulo,String cabeca,String corpo) {
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle(titulo);
		alert.setHeaderText(cabeca);
		alert.setContentText(corpo);
		alert.show();
	}
}
