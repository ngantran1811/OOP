package view;

import model.Pet;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;


public class PetView {

    private static final double WIDTH = 600;
    private static final double HEIGHT = 400;
    private static final double PET_SIZE = 60; // size of the pet in pixels
    

    private final Canvas canvas = new Canvas(WIDTH, HEIGHT);
    private final Pet pet;

    // add image from resources
    private final Image background = new Image(getClass().getResource("/background.jpg").toExternalForm());
    private final Image petImage = new Image(getClass().getResource("/hamsteri.png").toExternalForm());

    public PetView(Pet pet) {
        this.pet = pet;
    }

    public Canvas getCanvas() {
        return canvas;
    }

    public double getWidth() {
        return WIDTH;
    }

    public double getHeight() {
        return HEIGHT;
    }

    // draw the background
    public void draw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();

    
        gc.drawImage(background, 0, 0, WIDTH, HEIGHT);


        // draw the pet at a fixed size, centered on its location
        double drawX = pet.getX() - PET_SIZE / 2;
        double drawY = pet.getY() - PET_SIZE / 2;
        gc.drawImage(petImage, drawX, drawY, PET_SIZE, PET_SIZE);
    }
}