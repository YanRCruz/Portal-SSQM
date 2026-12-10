module com.ssqm.portal {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;
    requires com.calendarfx.view;
    requires javafx.base;
    requires javafx.graphics;
    requires ical4j.core;

    exports com.ssqm.portal to javafx.graphics;

    opens com.ssqm.portal.view.views to javafx.fxml;
    opens com.ssqm.portal.view.views.discente to javafx.fxml;
    opens com.ssqm.portal.view.views.docente to javafx.fxml;
    opens com.ssqm.portal.view.views.tae to javafx.fxml;
}