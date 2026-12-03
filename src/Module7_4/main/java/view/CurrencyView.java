package view;

import controller.CurrencyController;
import datasource.MariaDbJpaConnection;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import entity.Currency;

import java.util.List;

public class CurrencyView extends Application {

    private CurrencyController controller;
    private ChoiceBox<Currency> sourceChoiceBox;
    private ChoiceBox<Currency> targetChoiceBox;
    private Label errorLabel;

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

        errorLabel = new Label();
        errorLabel.setWrapText(true);
        errorLabel.setStyle("-fx-text-fill: red;");

        Label sourceLabel = new Label("From :");
        sourceChoiceBox = new ChoiceBox<>();
        sourceChoiceBox.setMaxWidth(Double.MAX_VALUE);

        Label targetLabel = new Label("To :");
        targetChoiceBox = new ChoiceBox<>();
        targetChoiceBox.setMaxWidth(Double.MAX_VALUE);

        // Load currencies from the database
        refreshCurrencies();

        VBox sourceBox = new VBox(10, sourceLabel, sourceChoiceBox);
        VBox targetBox = new VBox(10, targetLabel, targetChoiceBox);
        sourceBox.setPrefWidth(250);
        targetBox.setPrefWidth(250);
        HBox currencySelectionLayout = new HBox(20, sourceBox, targetBox);

        Button convertButton = new Button("Convert");
        Button addCurrencyButton = new Button("Add New Currency");
        HBox buttonLayout = new HBox(12, convertButton, addCurrencyButton);

        Label resultLabel = new Label("Converted amount:");
        TextField resultField = new TextField();
        resultField.setEditable(false);
        resultField.setPromptText("Result here");

        // Convert button action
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
            } catch (Exception e) {
                errorLabel.setText("Database error: Unable to fetch exchange rates.");
            }
        });

        // open new window to add a currency
        addCurrencyButton.setOnAction(event -> {
            openAddCurrencyWindow();
            refreshCurrencies();  // reload the box after window closes
        });

        VBox rootLayout = new VBox(12);
        rootLayout.setPadding(new Insets(20));
        rootLayout.getChildren().addAll(
                instructionLabel,
                amountLabel,
                amountField,
                currencySelectionLayout,
                buttonLayout,
                resultLabel,
                resultField,
                errorLabel
        );

        Scene scene = new Scene(rootLayout, 550, 420);
        if (getClass().getResource("/style.css") != null) {
            scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        }

        stage.setTitle("Currency Converter");
        stage.setScene(scene);
        stage.show();
    }

    // get the latest currency list from the database and updates both ChoiceBoxes
    private void refreshCurrencies() {
        try {
            List<Currency> currencies = controller.getCurrencies();

            sourceChoiceBox.getItems().setAll(currencies);
            targetChoiceBox.getItems().setAll(currencies);
        } catch (Exception e) {
            errorLabel.setText("Database error");
        }
    }

    // creating and saving a new Currency
    private void openAddCurrencyWindow() {
        Stage addStage = new Stage();
        addStage.setTitle("Add New Currency");
        addStage.initModality(Modality.APPLICATION_MODAL); // this for block interaction with main window until close

        Label abbrLabel = new Label("Abbreviation:");
        TextField abbrField = new TextField();
        abbrField.setPromptText("letter code");

        Label nameLabel = new Label("Currency Name");
        TextField nameField = new TextField();
        nameField.setPromptText("Full name");

        Label rateLabel = new Label("Exchange Rate (to USD):");
        TextField rateField = new TextField();
        rateField.setPromptText("e.g., 0.0067");

        Label popupErrorLabel = new Label();
        popupErrorLabel.setStyle("-fx-text-fill: red;");
        popupErrorLabel.setWrapText(true);

        Button saveButton = new Button("Save");

        saveButton.setOnAction(event -> {
            popupErrorLabel.setText("");
            String abbr = abbrField.getText().trim().toUpperCase();
            String name = nameField.getText().trim();
            String rateText = rateField.getText().trim();

            if (abbr.isEmpty() || name.isEmpty() || rateText.isEmpty()) {
                popupErrorLabel.setText("All fields are required.");
                return;
            }

            try {
                double rate = Double.parseDouble(rateText);
                controller.addCurrency(abbr, name, rate);
                addStage.close();

            } catch (NumberFormatException e) {
                popupErrorLabel.setText("Exchange rate must be a valid number.");
            } catch (Exception e) {
                e.printStackTrace(); // handle error
                popupErrorLabel.setText("Error saving currency (abbreviation might already exist).");
            }
        });

        VBox popupLayout = new VBox(10, abbrLabel, abbrField, nameLabel, nameField, rateLabel, rateField, saveButton, popupErrorLabel);
        popupLayout.setPadding(new Insets(20));

        Scene popupScene = new Scene(popupLayout, 350, 340);
        if (getClass().getResource("/style.css") != null) {
            popupScene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        }

        addStage.setScene(popupScene);
        addStage.showAndWait(); 
    }

    @Override
    public void stop() {
        MariaDbJpaConnection.terminate();
    }
}