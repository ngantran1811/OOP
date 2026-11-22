package view;


import controller.DictionaryController;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.event.EventHandler;
import javafx.scene.layout.FlowPane;
import javafx.scene.control.Spinner;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class DictionaryView extends Application {
    private DictionaryController controller;

    @Override
    public void init() {
        controller = new DictionaryController();
    }

    @Override 
    public void start(Stage stage) {
        // create 3 components interface
        TextField wordInput = new TextField();
        wordInput.setPromptText("Enter a word");

        Button searchButton = new Button("Search");

        Label meaningLabel = new Label("Meaning will be displayed here");
        meaningLabel.setWrapText(true);
        meaningLabel.setMaxWidth(300);

        // set the action for the search button
        searchButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                String word = wordInput.getText();
                String meaning = controller.searchWord(word);
                meaningLabel.setText(meaning);
            }
        });

        // add method search for word
        searchButton.setOnAction(new EventHandler<ActionEvent>() {
        @Override
        public void handle(ActionEvent event) {
            String word = wordInput.getText();
            String result = controller.searchWord(word);
            meaningLabel.setText(result);
    }
});

        // flowpane
        FlowPane pane = new FlowPane();
        pane.setPadding(new Insets(10));
        pane.setVgap(10);   
        pane.setHgap(10);
        pane.setAlignment(Pos.CENTER);
        pane.getChildren().addAll(wordInput, searchButton, meaningLabel);

        // for interface
        Scene scene = new Scene(pane, 500, 200);
        stage.setTitle("Dictionary");
        stage.setScene(scene);
        stage.show();

}
    
}
