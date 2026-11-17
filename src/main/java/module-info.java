module com.ssqm.portal {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.ssqm.portal.controller to javafx.fxml;
    exports com.ssqm.portal.controller;
    exports com.ssqm.portal;

    exports com.ssqm.portal.controller.discente;
    opens com.ssqm.portal.controller.discente to javafx.fxml;

    exports com.ssqm.portal.controller.docente;
    opens com.ssqm.portal.controller.docente to javafx.fxml;

    exports com.ssqm.portal.controller.tecnico;
    opens com.ssqm.portal.controller.tecnico to javafx.fxml;
}