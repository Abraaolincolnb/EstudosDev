package com.javafxui;

import javafx.application.Application;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

public class JavaFxLauncher extends Application {

    private ConfigurableApplicationContext context;

    public static void main(String[] args) {
        Application.launch(JavaFxLauncher.class, args);
    }

    @Override
    public void init() {
        context = new SpringApplicationBuilder(JavafxuiApplication.class)
                .run();
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("JavaFX + Spring Boot");
        stage.setWidth(800);
        stage.setHeight(600);
        stage.show();
    }

    @Override
    public void stop() {
        context.close();
    }
}