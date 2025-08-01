package com.gabriel.elegantwriter;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class Controller {
	Service service =  new Service();

    @FXML
    private Button inputButtonMakeElegant;

    @FXML
    private TextArea inputTextAreaNewText;

    @FXML
    private TextArea inputTextAreaText;

    @FXML
    public void onActionMakeElegant() {
    	String elegantText = service.MakeElegant(inputTextAreaText.getText());
    	Views.AlertInformation("ELEGANT TEXT", "your elegant text is ready","click em OK para continuar");
    	inputTextAreaNewText.setText(elegantText);
    	
    	
    }
    //--------------------------------------------
    

}