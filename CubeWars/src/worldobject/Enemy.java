package worldobject;

import java.awt.Color;

public class Enemy {
	
	public static Color color = Color.RED;
	
	private static Enemy instance;
	
	public static Enemy getInstance() {
		if(instance == null)
			instance = new Enemy();
		return instance;
	}
	
	public double x = 0;
    public double y = 0;
    public double width = 200;
    public double height = 200;
    public double xVel = 4;
    public double yVel = 5;
    public double health = 5000;
    public boolean isAlive = true;
    
    public void reset() {
    	this.x = 0;
    	this.y = 0;
        this.width = 200;
        this.height = 200;
        this.xVel = 4;
        this.yVel = 5;
        this.health = 5000;
        this.isAlive = true;
    }
}
