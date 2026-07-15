module com.ltt.quizapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.sql;
    

    opens com.ltt.quizapp to javafx.fxml;
    opens com.ltt.pojo to javafx.base;

    exports com.ltt.quizapp;
   
}