module com.analyze.cookie {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires com.alibaba.fastjson2;

    opens com.analyze.cookie to javafx.fxml;
    exports com.analyze.cookie;
    exports com.analyze.cookie.controller;
    opens com.analyze.cookie.controller to javafx.fxml;
    exports com.analyze.cookie.entity;
    opens com.analyze.cookie.entity to com.alibaba.fastjson2;
}