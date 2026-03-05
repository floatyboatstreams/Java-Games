package worldobject;

import java.awt.Color;

public class Bullet {

	public static Color color = new Color(225, 150, 0);
	
	public double x;
	public double y;
	public double width;
	public double height;
	public double xVel;
	public boolean isAlive;
	
	public Bullet(double x, double y, double xVel) {
		this.x = x;
        this.y = y;
        this.width = 5;
        this.height = 5;
        this.xVel = xVel;
        this.isAlive = true;
	}
	
}
