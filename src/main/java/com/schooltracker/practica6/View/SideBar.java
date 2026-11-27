package com.schooltracker.practica6.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;

public class SideBar extends VBox {

    private static final double SIDEBAR_WIDTH = 250.0;

    public SideBar() {
        this.setMinWidth(SIDEBAR_WIDTH);
        this.setPrefWidth(SIDEBAR_WIDTH);
        this.setMaxWidth(SIDEBAR_WIDTH);
        this.setMaxHeight(Double.MAX_VALUE);
        this.getStyleClass().add("side-bar");

        VBox contenido = new VBox(10);
        contenido.setPadding(new Insets(10, 14, 16, 14));
        contenido.setAlignment(Pos.TOP_LEFT);
        contenido.setFillWidth(true);

        contenido.getChildren().addAll(

        );
    }
}
