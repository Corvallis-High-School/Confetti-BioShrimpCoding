package edu.corvallis.processing;

public class Confetti {
    // Instance variable: every Confetti object gets its own size
    private int size;
    private int speed;
    private int x;
    private int y;
    private int RED;
    private int BLUE;
    private int GREEN; 
    private int rotation;
    private int drift;
    
    // TODO: What else does a piece of confetti need to know about itself?
    // Ideas: x, y, speed, color (r, g, b), rotation, drift



    // Constructor: runs once when a new Confetti object is created
    // No parameters: the piece picks its own random size (3 to 15)
    public Confetti() {
        size = (int)(Math.random()*13+3);
        speed = (int)(Math.random()*13)+3;
        x = (int)(Math.random()*800)+1;
        y = (int)(Math.random()*600)+1;
        RED = (int)(Math.random()*255)+1;
        BLUE = (int)(Math.random()*255)+1;
        GREEN = (int)(Math.random()*255)+1;
    }

    // Overloaded constructor: the caller chooses the size
    public Confetti(int s) {
        size = s;
    }

    // Getter: lets other classes READ the size
    public int getSize() {
        return size;
    }

    // Setter: lets other classes CHANGE the size
    public void setSize(int s) {
        size = s;
    }
    // TODO: Add a fall() method that moves this piece down the screen

    public int getRED() {
        return RED;
    }

    public int getBLUE() {
        return BLUE;
    }

    public int getGREEN() {
        return GREEN;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getSpeed() {
        return speed;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setRotation(int rotation) {
        this.rotation = rotation;
    }

    public void setDrift(int drift) {
        this.drift = drift;
    }

    public int getRotation() {
        return rotation;
    }

    public int getDrift() {
        return drift;
    }
    public void setRandomX(){
        this.x =(int)(Math.random()*800)+1;
    }

    public void fall(){
        x-=0.5;
        if(x>800){
            
        }
    }
} // end Confetti class