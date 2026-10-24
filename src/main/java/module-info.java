module com.ssqm.portal {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.ssqm.portal.controller to javafx.fxml;
    exports com.ssqm.portal.controller;

    opens com.ssqm.portal to javafx.fxml;
    exports com.ssqm.portal;
}