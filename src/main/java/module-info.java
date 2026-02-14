module com.sushigame {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    
    opens com.sushigame to javafx.fxml;
    opens com.sushigame.controller to javafx.fxml;
    opens com.sushigame.model to javafx.fxml;
    opens com.sushigame.util to javafx.fxml;
    
    exports com.sushigame;
    exports com.sushigame.controller;
    exports com.sushigame.model;
    exports com.sushigame.util;
}
