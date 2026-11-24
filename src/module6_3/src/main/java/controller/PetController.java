package controller;

import model.Pet;


public class PetController {

    // set the pixel for moving
    private static final double SPEED = 3.0;

    private final Pet pet;

    // place where the pet is heading following the mouse
    private double targetX;
    private double targetY;

    // true if it walk
    private boolean moving = false;

    public PetController(Pet pet) {
        this.pet = pet;
    }

    // set the limitation
    public void setTarget(double mouseX, double mouseY) {
        targetX = mouseX;
        targetY = mouseY;
        moving = true;
    }

    public void stop() {
        moving = false;
    }

    // update the pet after moving
    public void update() {
        if (!moving) {
            return;
        }

        // the distance from the pet to the target, on each axis
        double dx = targetX - pet.getX();
        double dy = targetY - pet.getY();

        // calculate the distance bw cursor and hamster when moving
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance <= SPEED) {
            // pet stop at the cursor
            
            pet.setX(targetX);
            pet.setY(targetY);
            moving = false;
        } else {

            // // Move one step of length SPEED in the direction of the target
            
            pet.setX(pet.getX() + dx / distance * SPEED);
            pet.setY(pet.getY() + dy / distance * SPEED);
        }
    }
}