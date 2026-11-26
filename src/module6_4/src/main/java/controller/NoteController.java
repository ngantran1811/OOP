package controller;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import model.Note;
import model.Notebook;

public class NoteController {

    // connect UI elements from note_view.fxml
    @FXML
    private TextField titleField;

    @FXML
    private TextArea contentArea;

    @FXML
    private ListView<Note> noteListView;

    private Notebook notebook = new Notebook();

    // for "Add" button
    @FXML
    private void handleAddNote() {
        // ask for input
        String title = titleField.getText();
        String content = contentArea.getText();

        // check if user text or not
        if (title.isEmpty() && content.isEmpty()) {
            return; 
        }

        // create a note and save it
        Note newNote = new Note(title, content);
        notebook.addNote(newNote);

        // display the note
        noteListView.getItems().add(newNote);

        // clear the input boxes for the next note
        titleField.clear();
        contentArea.clear();
    }

    // for the user clicks on a note in the ListView
    @FXML
    private void handleSelectNote() {
        // get the note the user clicked on

        Note selectedNote = noteListView.getSelectionModel().getSelectedItem();

        // then show the content in the box
        if (selectedNote != null) {

            titleField.setText(selectedNote.getTitle());
            contentArea.setText(selectedNote.getContent());
        }
    }

    // for the user clicks the Update button
    @FXML
    private void handleUpdateNote() {
        // get the note the user clicked on
        
        Note selectedNote = noteListView.getSelectionModel().getSelectedItem();

        if (selectedNote != null) {

            //  update the content
            selectedNote.setTitle(titleField.getText());
            selectedNote.setContent(contentArea.getText());

            // refreesh and update it
            noteListView.refresh();
            titleField.clear();
            contentArea.clear();
        }
    }

    // for the user clicks the Delete button
    @FXML
    private void handleDeleteNote() {
        Note selectedNote = noteListView.getSelectionModel().getSelectedItem();

        if (selectedNote != null) {
            // for removing the content
            notebook.removeNote(selectedNote);
            noteListView.getItems().remove(selectedNote);

            titleField.clear();
            contentArea.clear();
        }
    }
}