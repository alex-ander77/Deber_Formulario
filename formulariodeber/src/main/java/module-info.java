module com.example.formulariodeber {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.postgresql.jdbc;

    opens com.example.formulariodeber to javafx.fxml;
    exports com.example.formulariodeber;
}