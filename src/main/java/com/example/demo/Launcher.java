package com.example.demo;

import javafx.animation.RotateTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.Group;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Launcher extends Application {

    private static final Random random = new Random();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Aero Dynamics Weather Widget");

        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");
        root.setPadding(new Insets(15, 20, 15, 20));

        // Top: City Name
        Label cityLabel = new Label("CITY NAME");
        cityLabel.getStyleClass().add("city-label");
        BorderPane.setAlignment(cityLabel, Pos.CENTER);
        root.setTop(cityLabel);

        // Center: Weather Details
        VBox centerBox = new VBox(10);
        centerBox.setAlignment(Pos.CENTER);

        Label temperatureLabel = new Label("22°C");
        temperatureLabel.getStyleClass().add("temperature-label");

        Label conditionLabel = new Label("Clear Sky");
        conditionLabel.getStyleClass().add("condition-label");

        // Aero Dynamics themed shape (compass)
        Group compass = createCompass();
        RotateTransition rotateTransition = new RotateTransition(Duration.seconds(10), compass);
        rotateTransition.setByAngle(360);
        rotateTransition.setCycleCount(RotateTransition.INDEFINITE);
        rotateTransition.play();

        // Additional Aero Dynamics Info
        GridPane aeroDetails = new GridPane();
        aeroDetails.setAlignment(Pos.CENTER);
        aeroDetails.setHgap(20);
        aeroDetails.setVgap(10);
        aeroDetails.setPadding(new Insets(10, 0, 0, 0));

        Label flightConditions = new Label("Flight Conditions: Good");
        flightConditions.getStyleClass().add("aero-label");
        Label wind = new Label("Wind: 10 kts NW");
        wind.getStyleClass().add("aero-label");
        Label visibility = new Label("Visibility: 10 km");
        visibility.getStyleClass().add("aero-label");

        aeroDetails.add(flightConditions, 0, 0, 2, 1);
        aeroDetails.add(wind, 0, 1);
        aeroDetails.add(visibility, 1, 1);

        centerBox.getChildren().addAll(temperatureLabel, conditionLabel, compass, aeroDetails);
        root.setCenter(centerBox);

        // Bottom: Forecast and Controls
        VBox bottomBox = new VBox(15);
        bottomBox.setAlignment(Pos.CENTER);

        HBox forecastBox = new HBox(20);
        forecastBox.setAlignment(Pos.CENTER);
        List<Label> forecastTempLabels = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            VBox dayForecast = new VBox(5);
            dayForecast.setAlignment(Pos.CENTER);
            Label dayLabel = new Label("Day " + (i + 1));
            dayLabel.getStyleClass().add("forecast-day");
            Label tempLabel = new Label("18°C");
            tempLabel.getStyleClass().add("forecast-temp");
            forecastTempLabels.add(tempLabel);
            dayForecast.getChildren().addAll(dayLabel, tempLabel);
            forecastBox.getChildren().add(dayForecast);
        }

        GridPane controls = new GridPane();
        controls.setAlignment(Pos.CENTER);
        controls.setHgap(10);
        TextField cityInput = new TextField();
        cityInput.setPromptText("Enter City");
        cityInput.getStyleClass().add("text-field");
        Button refreshButton = new Button("Refresh");
        refreshButton.getStyleClass().add("button");
        refreshButton.disableProperty().bind(cityInput.textProperty().isEmpty());

        // Add the action for the refresh button
        refreshButton.setOnAction(e -> {
            String city = cityInput.getText();
            if (city != null && !city.trim().isEmpty()) {
                cityLabel.setText(city.trim().toUpperCase());
                updateWeatherData(temperatureLabel, conditionLabel, flightConditions, wind, visibility, forecastTempLabels);
            }
        });

        controls.add(cityInput, 0, 0);
        controls.add(refreshButton, 1, 0);

        bottomBox.getChildren().addAll(forecastBox, controls);
        root.setBottom(bottomBox);

        Scene scene = new Scene(root, 400, 600);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void updateWeatherData(Label temp, Label condition, Label flight, Label wind, Label visibility, List<Label> forecastLabels) {
        // Simulate fetching new weather data
        String[] conditions = {"Clear Sky", "Partly Cloudy", "Overcast", "Light Rain", "Windy"};
        String[] flightConditions = {"Good", "Marginal", "Poor"};
        String[] windDirections = {"N", "NE", "E", "SE", "S", "SW", "W", "NW"};

        int newTemp = -5 + random.nextInt(35);
        int newWindSpeed = 5 + random.nextInt(25);
        int newVisibility = 1 + random.nextInt(15);
        String newCondition = conditions[random.nextInt(conditions.length)];
        String newFlightCondition = flightConditions[random.nextInt(flightConditions.length)];
        String newWindDir = windDirections[random.nextInt(windDirections.length)];

        // Update main display
        temp.setText(newTemp + "°C");
        condition.setText(newCondition);
        flight.setText("Flight Conditions: " + newFlightCondition);
        wind.setText("Wind: " + newWindSpeed + " kts " + newWindDir);
        visibility.setText("Visibility: " + newVisibility + " km");

        // Update forecast display
        for (Label label : forecastLabels) {
            int forecastTemp = newTemp - 5 + random.nextInt(10);
            label.setText(forecastTemp + "°C");
        }
    }

    private Group createCompass() {
        Circle compassBody = new Circle(40);
        compassBody.getStyleClass().add("compass-body");

        Line needle = new Line(0, -35, 0, 35);
        needle.getStyleClass().add("compass-needle");

        Text north = new Text("N");
        north.getStyleClass().add("compass-text");
        north.setY(-45);

        return new Group(compassBody, needle, north);
    }

    public static void main(String[] args) {
        launch(args);
    }
}