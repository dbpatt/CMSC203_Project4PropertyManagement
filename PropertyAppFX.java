/*
 * Class: CMSC203
 * Instructor: Grigoriy Grinberg
 * Description: JavaFX GUI application that manages properties using a ManagementCompany object.
 * Due: 03/30/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Derrick Patterson
 */

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class PropertyAppFX extends Application {

    private ManagementCompany managementCompany;
    private TextField propertyNameField;
    private TextField cityField;
    private TextField rentAmountField;
    private TextField ownerField;
    private TextArea displayArea;

    @Override
    public void start(Stage stage) {

        // Initialize management company
        managementCompany = new ManagementCompany("Campus Realty", "123-45-6789");

        // Initialize text fields
        propertyNameField = new TextField();
        cityField = new TextField();
        rentAmountField = new TextField();
        ownerField = new TextField();
        displayArea = new TextArea();
        displayArea.setEditable(false);

        // Labels
        Label nameLabel = new Label("Property Name:");
        Label cityLabel = new Label("City:");
        Label rentLabel = new Label("Rent Amount:");
        Label ownerLabel = new Label("Owner:");

        // Buttons
        Button addPropertyButton = new Button("Add Property");
        Button totalRentButton = new Button("Show Total Rent");
        Button showAllButton = new Button("Show All Properties");

        // Button actions
        addPropertyButton.setOnAction(e -> {
            try {
                String propertyName = propertyNameField.getText();
                String city = cityField.getText();
                double rentAmount = Double.parseDouble(rentAmountField.getText());
                String owner = ownerField.getText();

                Property p = new Property(propertyName, city, rentAmount, owner);
                int result = managementCompany.addProperty(p);

                if (result == -1) {
                    displayArea.setText("Error: Maximum number of properties reached.");
                } else {
                    displayArea.setText("Property added successfully at index " + result);
                }

                propertyNameField.clear();
                cityField.clear();
                rentAmountField.clear();
                ownerField.clear();
            } catch (NumberFormatException ex) {
                displayArea.setText("Error: Please enter a valid rent amount.");
            }
        });

        totalRentButton.setOnAction(e -> {
            displayArea.setText("Total Rent: $" + managementCompany.totalRent());
        });

        showAllButton.setOnAction(e -> {
            displayArea.setText(managementCompany.toString());
        });

        // Layout
        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10);
        inputGrid.setVgap(10);
        inputGrid.setPadding(new Insets(10));
        inputGrid.add(nameLabel, 0, 0);
        inputGrid.add(propertyNameField, 1, 0);
        inputGrid.add(cityLabel, 0, 1);
        inputGrid.add(cityField, 1, 1);
        inputGrid.add(rentLabel, 0, 2);
        inputGrid.add(rentAmountField, 1, 2);
        inputGrid.add(ownerLabel, 0, 3);
        inputGrid.add(ownerField, 1, 3);

        HBox buttonBox = new HBox(10, addPropertyButton, totalRentButton, showAllButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10));

        VBox layout = new VBox(10, inputGrid, buttonBox, displayArea);
        layout.setPadding(new Insets(10));

        // Set scene and show
        stage.setScene(new Scene(layout, 500, 400));
        stage.setTitle("Property Management Application");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}