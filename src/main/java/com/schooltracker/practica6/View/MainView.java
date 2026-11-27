package com.schooltracker.practica6.View;

import java.net.URL;
import javafx.scene.layout.BorderPane;

public class MainView extends BorderPane {

    private final NavBar navBar;
    private final SideBar sideBar;

    public MainView() {
        this.getStyleClass().add("main-screen");
        this.setMaxWidth(Double.MAX_VALUE);
        applyStylesheet();

        this.navBar = new NavBar("Practica 6 - Ordenamientos");
        this.sideBar = new SideBar();

        this.setTop(this.navBar);
        this.setLeft(this.sideBar);
    }

    private void applyStylesheet() {
        URL cssUrl = getClass().getResource("/styles.css");
        if (cssUrl != null) {
            this.getStylesheets().add(cssUrl.toExternalForm());
        }
    }

    public NavBar getNavBar() {
        return navBar;
    }

    public SideBar getSideBar() {
        return sideBar;
    }
}