package worldobject;

import java.awt.Color;

import gui.MainPanel;

public class Player {
	
	private static Player instance;
	
	public static Player getInstance() {
		if(instance == null)
			instance = new Player();
		return instance;
	}
	
	public double x = MainPanel.DEFAULT_SIZE.getWidth()/2 - 25;
	public double y = MainPanel.DEFAULT_SIZE.getHeight() - 50 - 50;
	public double width = 50;
	public double height = 50;
	public double xVel = 0;
	public double yVel = 0;
	public int jumpVelocity = -26;
	public int speed = 8;
	public boolean isJumping = false;
	public boolean isShooting = false;
	public boolean isAlive = true;
	public Color color = Color.BLUE;

	public boolean jump = false;
	public boolean down = false;
	public boolean left = false;
	public boolean right = false;
	
	public void reset() {
		this.x = MainPanel.DEFAULT_SIZE.getWidth()/2 - 25;
		this.y = MainPanel.DEFAULT_SIZE.getHeight() - 50 - 50;
		this.width = 50;
		this.height = 50;
		this.xVel = 0;
		this.yVel = 0;
		this.jumpVelocity = -26;
		this.speed = 8;
		this.isJumping = false;
		this.isShooting = false;
		this.isAlive = true;

		this.jump = false;
		this.down = false;
		this.left = false;
		this.right = false;
	}
	
}
