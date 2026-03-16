module sio.aquasio {
    requires javafx.controls;
    requires javafx.fxml;


    opens sio.aquasio to javafx.fxml;
    exports sio.aquasio;
}