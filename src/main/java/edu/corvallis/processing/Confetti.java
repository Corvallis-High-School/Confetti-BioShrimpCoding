package edu.corvallis.processing;

public class Confetti {
    // Instance variable: every Confetti object gets its own size
    private int size;
    private double speed;
    private double x;
    private double originalX;
    private int y;
    private int RED;
    private int BLUE;
    private int GREEN; 
    private int rotation;
    private double driftDir = -0.75;
    private double driftTime = 0; 
    
    // TODO: What else does a piece of confetti need to know about itself?
    // Ideas: x, y, speed, color (r, g, b), rotation, drift



    // Constructor: runs once when a new Confetti object is created
    // No parameters: the piece picks its own random size (3 to 15)
    public Confetti() {
        size = (int)(Math.random()*13+3);
        speed = 1;
        x = (int)(Math.random()*800)+1;
        originalX = x;
        driftTime = Math.random() * 300;  
        y = (int)(Math.random()*600)+1;
        RED = (int)(Math.random()*255)+1;
        BLUE = (int)(Math.random()*255)+1;
        GREEN = (int)(Math.random()*255)+1;
    }

    // Overloaded constructor: the caller chooses the size
    public Confetti(int s) {
        size = s;
        speed = 1;
        x = (int)(Math.random()*800)+1;
        originalX = x;
        driftTime = Math.random() * 300;  
        y = (int)(Math.random()*600)+1;
        RED = (int)(Math.random()*255)+1;
        BLUE = (int)(Math.random()*255)+1;
        GREEN = (int)(Math.random()*255)+1;
    }
    public Confetti(double x, int s, int y) {
        size = s;
        speed = 1;
        this.x = x;
        originalX = x;
        driftTime = Math.random() * 300;  
        this.y = y;
        RED = (int)(Math.random()*255)+1;
        BLUE = (int)(Math.random()*255)+1;
        GREEN = (int)(Math.random()*255)+1;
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

    public void setX(double x) {
        this.x = x;
        this.originalX = x;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getSpeed() {
        return speed;
    }

    public double getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setRotation(int rotation) {
        this.rotation = rotation;
    }

    public void setDriftDir(double driftDir) {
        this.driftDir = driftDir;
    }

    public int getRotation() {
        return rotation;
    }

    public double getDriftDir() {
        return driftDir;
    }
    public void setRandomX(){
        this.x =(int)(Math.random()*800)+1;
        this.originalX = this.x;
    }

   public void fall() {
        y += speed;
        if (y > 600) {
            y=600-20;
        }
    }
    public void drift() {
        driftTime++;  

        double angle = (2 * Math.PI * driftTime) / 300;

        x = originalX + 5 * Math.sin(angle);
    }
}

