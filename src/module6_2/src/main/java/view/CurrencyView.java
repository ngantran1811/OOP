package view;

import controller.CurrencyController;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Currency;

public class CurrencyView extends Application {
    private CurrencyController controller;

    @Override
    public void init() {
        this.controller = new CurrencyController();
    }

    @Override
    public void start(Stage stage) {
        // ask for input
        Label amountLabel = new Label("Type the amount you want to convert ^^");
        TextField amountField = new TextField();
        amountField.setPromptText("Enter here");

        // 2 choice boxes for selecting curency
        Label sourceLabel = new Label("From :");
        ChoiceBox<Currency> sourceChoiceBox = new ChoiceBox<>();
        sourceChoiceBox.getItems().addAll(controller.getCurrencies()); 
        sourceChoiceBox.setMaxWidth(Double.MAX_VALUE);

        Label targetLabel = new Label("To :");
        ChoiceBox<Currency> targetChoiceBox = new ChoiceBox<>();
        targetChoiceBox.getItems().addAll(controller.getCurrencies());
        targetChoiceBox.setMaxWidth(Double.MAX_VALUE);

        // set the label
        VBox sourceBox = new VBox(10, sourceLabel, sourceChoiceBox);
        VBox targetBox = new VBox(10, targetLabel, targetChoiceBox);
        sourceBox.setPrefWidth(250);
        targetBox.setPrefWidth(250);

        // arrange 2 currency colums
        HBox currencySelectionLayout = new HBox(20, sourceBox, targetBox);

        // button
        Button convertButton = new Button("Convert");

        // display the amount
        Label resultLabel = new Label("Converted amount:");
        TextField resultField = new TextField();
        resultField.setEditable(false); // prevent manual editing of the result
        resultField.setPromptText("Result here");

        // for error handling
        Label errorLabel = new Label();
        errorLabel.setWrapText(true);

        //trigger controller to convert when button is clicked
        convertButton.setOnAction(new EventHandler<ActionEvent>() {

        @Override
            public void handle(ActionEvent event) {
                errorLabel.setText(""); // for prevent error
           try {
            String amountText = amountField.getText();
            if (amountText.isEmpty()) {
                errorLabel.setText("Please enter an amount.");
                return;
            }
            double amount = Double.parseDouble(amountText);
            Currency source = sourceChoiceBox.getValue();
            Currency target = targetChoiceBox.getValue();

            double convertedAmount = controller.convert(amount, source, target);

            // display 
            resultField.setText(String.format("%.2f %s", convertedAmount, target.getAbbreviation()));
        }
        catch (NumberFormatException e) {
            errorLabel.setText("Please enter a valid number.");
        }
        }
});

        // instruction for user
        Label instructionLabel = new Label("Hi, please enter an amount you want to change, and choose currencies, then click Convert!");
        instructionLabel.setWrapText(true);


        // organize the layout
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

        // set up the window 
        Scene scene = new Scene(rootLayout, 550, 400);

        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setTitle("Currency Converter");
        stage.setScene(scene);
        stage.show();
    }
}