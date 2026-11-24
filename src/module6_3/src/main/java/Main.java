import controller.PetController;
import model.Pet;
import view.PetView;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class Main extends Application {

    @Override
    public void start(Stage stage) {
        Pet pet = new Pet(300, 200);            // the pet starts in the middle
        PetView view = new PetView(pet);           // for view
        PetController controller = new PetController(pet); // for controller

        // mouse moves over the canvas 
        view.getCanvas().setOnMouseMoved(event ->
                controller.setTarget(event.getX(), event.getY()));

        // Mouse leaves the canvas then stop
        view.getCanvas().setOnMouseExited(event -> controller.stop());

        //  runs about 60 times per second
        AnimationTimer timer = new AnimationTimer() {

            @Override
            public void handle(long now) {
                controller.update(); 
                view.draw();         
            }
        };
        timer.start();

        // display the screen
        stage.setScene(new Scene(new StackPane(view.getCanvas()), view.getWidth(), view.getHeight()));
        stage.setTitle("Virtual Pet");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}