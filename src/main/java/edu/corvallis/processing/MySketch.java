package edu.corvallis.processing;

import java.util.ArrayList;

public class MySketch extends ProcessingSketch {

    // One Confetti object
    ArrayList<Confetti> pieces = new ArrayList<Confetti>();
   
@Override
    public void settings() {
        size(800, 600);
    }

    @Override
    public void setup() {
        textAlign(CENTER, CENTER);

        for (int i = 0; i < 80; i++) {
            pieces.add(new Confetti());
        }
    }

    @Override
    public void draw() {
       background(10, 15, 35);

        // Draw from back to front for proper layering
        drawSideBuildings();
        drawBillboards();
        drawCenterBuilding();
        for (Confetti piece : pieces) {
            piece.fall();
            piece.drift();
            drawConfetti(piece);
        }

    }

    //Custom Functions 
    // Draws one piece of confetti.
    // For now, every piece sits at the same spot and is white.
    // TODO: Once Confetti knows its own x, y, and color, use its getters here.
    public void drawConfetti(Confetti c) {
        
        noStroke();
        fill(c.getRED(), c.getGREEN(), c.getBLUE());
        rect((float)c.getX(), c.getY(), c.getSize(), c.getSize());
    } // end drawConfetti method

    // Click to give the piece a new random size (uses the setter)
    public void mousePressed() {
        Confetti c = new Confetti();
        c.setX(mouseX);
        pieces.add(c);

    }



    // SETTING THE SCENE:
    public void drawSideBuildings() {
        noStroke();

        // LEFT BUILDING: angles inward toward center
        fill(30, 35, 55);
        quad(0, 50, 250, 150, 250, 600, 0, 600);

        // RIGHT BUILDING: angles inward toward center
        fill(28, 32, 52);
        quad(550, 150, 800, 50, 800, 600, 550, 600);
    } // end drawSideBuildings method

    public void drawBillboards() {
        textSize(18);

        // LEFT SIDE BILLBOARDS
        fill(255, 100, 20);
        quad(20, 180, 220, 240, 220, 310, 20, 270);
        fill(255);
        text("BROADWAY", 120, 260);

        fill(20, 100, 200);
        quad(20, 320, 220, 360, 220, 430, 20, 400);
        fill(255);
        text("TIMES SQUARE", 120, 380);

        fill(50, 200, 100);
        quad(20, 450, 220, 480, 220, 550, 20, 520);
        fill(255);
        text("VISIBLE JAVA", 120, 500);

        // RIGHT SIDE BILLBOARDS
        fill(200, 20, 150);
        quad(580, 240, 780, 180, 780, 270, 580, 310);
        fill(255);
        text("BIGGEST", 680, 240);
        text("PARTY!", 680, 265);

        fill(100, 20, 180);
        quad(580, 360, 780, 320, 780, 400, 580, 430);
        fill(255);
        text("NYC", 680, 375);

        fill(220, 180, 30);
        quad(580, 480, 780, 450, 780, 520, 580, 550);
        fill(255);
        text("2027", 680, 500);
    } // end drawBillboards method

    public void drawCenterBuilding() {
        noStroke();

        // Main center building (ball drop tower)
        fill(35, 45, 75);
        rect(325, 120, 150, 480);
        fill(45, 55, 85);
        rect(325, 120, 150, 40);

        // The Ball Drop ball
        fill(200, 220, 255);
        circle(400, 180, 60);
        stroke(255, 255, 200);
        strokeWeight(2);
        noFill();
        circle(400, 180, 60);
        circle(400, 180, 45);
        circle(400, 180, 30);
        noStroke();

        // Main display screen
        fill(15, 40, 90);
        rect(340, 250, 120, 180);
        fill(255);
        textSize(56);
        text("2027", 400, 310);
        textSize(24);
        text("HAPPY", 400, 370);
        text("NEW YEAR", 400, 400);
    } // end drawCenterBuilding method

    //Main method
    public static void main(String[] args) {
        launch(MySketch.class);
    }
} // end Sketch class
