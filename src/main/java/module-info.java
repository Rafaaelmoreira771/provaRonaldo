module com.example.ronaldoaula05imc02 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ronaldoaula05imc02 to javafx.fxml;
    exports com.example.ronaldoaula05imc02;
    exports HelloApplication;
    opens HelloApplication to javafx.fxml;
    exports Controler;
    opens Controler to javafx.fxml;
    exports Laucher;
    opens Laucher to javafx.fxml;
    exports Cliente;
    opens Cliente to javafx.fxml;
}