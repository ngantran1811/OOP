package view;

import controller.CurrencyController;
import datasource.MariaDbConnection;
import entity.Currency;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.SQLException;

public class CurrencyView extends Application {

    private CurrencyController controller;

    @Override
    public void init() {
        this.controller = new CurrencyController();
    }

    @Override
    public void start(Stage stage) {
        Label instructionLabel = new Label("Hi, please enter an amount you want to change, and choose currencies, then click Convert!");
        instructionLabel.setWrapText(true);


        Label amountLabel = new Label("Type the amount you want to convert ^^");
        TextField amountField = new TextField();
        amountField.setPromptText("Enter here");

        Label errorLabel = new Label();
        errorLabel.setWrapText(true);
        errorLabel.setStyle("-fx-text-fill: red;");

        Label sourceLabel = new Label("From :");
        ChoiceBox<Currency> sourceChoiceBox = new ChoiceBox<>();
        sourceChoiceBox.setMaxWidth(Double.MAX_VALUE);

        Label targetLabel = new Label("To :");
        ChoiceBox<Currency> targetChoiceBox = new ChoiceBox<>();
        targetChoiceBox.setMaxWidth(Double.MAX_VALUE);

        try {
            sourceChoiceBox.getItems().addAll(controller.getCurrencies());
            targetChoiceBox.getItems().addAll(controller.getCurrencies());
        } catch (SQLException e) {
            errorLabel.setText("Database error: Unable to load currencies. Please check your database connection.");
        }

        VBox sourceBox = new VBox(10, sourceLabel, sourceChoiceBox);
        VBox targetBox = new VBox(10, targetLabel, targetChoiceBox);
        sourceBox.setPrefWidth(250);
        targetBox.setPrefWidth(250);
        HBox currencySelectionLayout = new HBox(20, sourceBox, targetBox);

        Button convertButton = new Button("Convert");

        Label resultLabel = new Label("Converted amount:");
        TextField resultField = new TextField();
        resultField.setEditable(false);
        resultField.setPromptText("Result here");

        convertButton.setOnAction(event -> {
            errorLabel.setText("");
            resultField.clear();

            try {
                String amountText = amountField.getText().trim();
                if (amountText.isEmpty()) {
                    errorLabel.setText("Please enter an amount.");
                    return;
                }

                Currency source = sourceChoiceBox.getValue();
                Currency target = targetChoiceBox.getValue();
                if (source == null || target == null) {
                    errorLabel.setText("Please select both source and target currencies.");
                    return;
                }

                double amount = Double.parseDouble(amountText);
                double convertedAmount = controller.convert(amount, source, target);

                resultField.setText(String.format("%.2f %s", convertedAmount, target.getAbbreviation()));
            } catch (NumberFormatException e) {
                errorLabel.setText("Please enter a valid number.");
            } catch (SQLException e) {

                // display an error message if the database is unavailable
                errorLabel.setText("Database connection error: Unable to fetch exchange rates.");
            }
        });

        VBox rootLayout = new VBox(12);
        rootLayout.setPadding(new Insets(20));
        rootLayout.getChildren().addAll(
            instructionLabel,
            amountLabel,
            amountField,
            currencySelectionLayout,
            convertButton,
            resultLabel,
            resultField,
            errorLabel
        );

        Scene scene = new Scene(rootLayout, 550, 400);
        if (getClass().getResource("/style.css") != null) {
            scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        }

        stage.setTitle("Currency Converter");
        stage.setScene(scene);
        stage.show();
    }

    // close database connection when application window closes
    @Override
    public void stop() {
        MariaDbConnection.terminate();
    }
}