package core;

import java.util.concurrent.ConcurrentLinkedDeque;

import gui.MainPanel;
import worldobject.Bullet;
import worldobject.Enemy;
import worldobject.Grass;
import worldobject.Player;

public class Game implements Runnable {

	private static Game instance;
	
	private long pastTime = 0;
	private long currentTime = 0;
	private long deltaTime = 0;
	
	private double gravity = 0;
	public ConcurrentLinkedDeque<Bullet> bullets = new ConcurrentLinkedDeque<>();
	
	public static Game getInstance() {
		if(instance == null)
			instance = new Game();
		return instance;
	}
	
	@Override
	public void run() {
		while(true) {
			currentTime = System.currentTimeMillis();
			if(currentTime - pastTime + deltaTime >= 1000/60) {
				this.update();
				deltaTime = System.currentTimeMillis() - currentTime;
				pastTime = currentTime;
			}
			MainPanel.getInstance().repaint();
		}
	}
	
	public void update() {
		
		processBullets();
		
		Player.getInstance().xVel = 0;
		Player.getInstance().yVel = 0;
		
		updatePositions();
		
		this.gravity += 0.75;
		Player.getInstance().yVel += gravity;
		
		Player.getInstance().x += Player.getInstance().xVel;
		Player.getInstance().y += Player.getInstance().yVel;
		
		processCollisions();
		
		if(Enemy.getInstance().health <= 0){
			Enemy.getInstance().isAlive = false;
		}
	}
	
	private void updatePositions() {
		//Player
		if(Player.getInstance().jump && !Player.getInstance().isJumping){
			Player.getInstance().isJumping = true;
			gravity = Player.getInstance().jumpVelocity;
		}
		if(Player.getInstance().left){
			Player.getInstance().xVel -= Player.getInstance().speed;
		}
		if(Player.getInstance().right){
			Player.getInstance().xVel += Player.getInstance().speed;
		}
		
		//bullets
        bullets.forEach(bullet -> {
          bullet.x += bullet.xVel;
        });
        
        Enemy.getInstance().x += Enemy.getInstance().xVel;
        Enemy.getInstance().y += Enemy.getInstance().yVel;
	}
	
	private void processBullets() {
		if(Player.getInstance().isShooting && Player.getInstance().isAlive){
			if(Player.getInstance().x + Player.getInstance().width/2 > Enemy.getInstance().x + Enemy.getInstance().width/2){
				bullets.addLast(
						new Bullet(
								Player.getInstance().x + Player.getInstance().width/2,
								Player.getInstance().y + Player.getInstance().height/2,
								-11
						)
				);
			} else {
				bullets.addLast(
						new Bullet(
								Player.getInstance().x + Player.getInstance().width/2,
								Player.getInstance().y + Player.getInstance().height/2,
								11
						)
				);
			}
			
			if(bullets.size() > 100){
				bullets.pop();
			}
		}
	}
	
	private void processCollisions() {
		//Grass
		if(Player.getInstance().y + Player.getInstance().height >= Grass.getInstance().y){
			Player.getInstance().y = Grass.getInstance().y - Player.getInstance().height;
			gravity = 0;
			Player.getInstance().isJumping = false;
		}
		//player screen bounds
        if(Player.getInstance().x < 0){
        	Player.getInstance().x = 0;
        }
        if(Player.getInstance().x + Player.getInstance().height > MainPanel.DEFAULT_SIZE.getWidth()){
        	Player.getInstance().x = MainPanel.DEFAULT_SIZE.getWidth() - Player.getInstance().width;
        }
        
		//enemy
		if(Enemy.getInstance().x < 0 || Enemy.getInstance().x + Enemy.getInstance().width > MainPanel.DEFAULT_SIZE.getWidth()){
			Enemy.getInstance().xVel = -Enemy.getInstance().xVel;
		}
		if(Enemy.getInstance().y < 0 || Enemy.getInstance().y + Enemy.getInstance().height > Grass.getInstance().y){
			Enemy.getInstance().yVel = -Enemy.getInstance().yVel;
		}
		
		bullets.forEach(bullet -> {
			if(bullet.isAlive){
				if(bullet.x + bullet.width >= Enemy.getInstance().x
						&& bullet.x <= Enemy.getInstance().x + Enemy.getInstance().width
						&& bullet.y + bullet.height >= Enemy.getInstance().y
						&& bullet.y <= Enemy.getInstance().y + Enemy.getInstance().height){
					
					Enemy.getInstance().health -= 1;
					bullet.isAlive = false;
				}
			}
		});
		
		//enemy-player
        if(Enemy.getInstance().isAlive){
			if(Player.getInstance().x + Player.getInstance().width >= Enemy.getInstance().x
					&& Player.getInstance().x <= Enemy.getInstance().x + Enemy.getInstance().width
					&& Player.getInstance().y + Player.getInstance().height >= Enemy.getInstance().y
					&& Player.getInstance().y <= Enemy.getInstance().y + Enemy.getInstance().height){
				
				Player.getInstance().isAlive = false;
				bullets.clear();
			}
		}
	}
	
}
