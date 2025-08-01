module com.gabriel.elegantwriter {
    requires javafx.controls;
    requires javafx.fxml;
	requires google.genai;


    opens com.gabriel.elegantwriter to javafx.fxml;
    exports com.gabriel.elegantwriter;
}