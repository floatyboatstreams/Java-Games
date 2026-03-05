package gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.JPanel;

import core.Game;
import worldobject.Bullet;
import worldobject.Enemy;
import worldobject.Grass;
import worldobject.Player;

public class MainPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private static MainPanel instance;
	public static final Dimension DEFAULT_SIZE = new Dimension(900, 600);
	
	public static MainPanel getInstance() {
		if(instance == null)
			instance = new MainPanel();
		return instance;
	}
	
	public MainPanel() {
		this.setPreferredSize(DEFAULT_SIZE);
		this.setBackground(Color.WHITE);
	}
	
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.clearRect(0, 0, this.getWidth(), this.getHeight());
		
		//Enemy
		if(!Enemy.getInstance().isAlive) {
			g.setColor(Color.GREEN);
			g.setFont(new Font("Arial", 1, 75));
            g.drawString("YOU WIN!!", 260, (int)(MainPanel.DEFAULT_SIZE.getHeight()/2));
		} else {
			g.setColor(Enemy.color);
	        g.fillRect((int)Enemy.getInstance().x, (int)Enemy.getInstance().y,
	        		(int)Enemy.getInstance().width, (int)Enemy.getInstance().height);
	        
	        //health
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", 1, 24));
            g.drawString("Enemy Health:" + ((int)Enemy.getInstance().health), 15, 24 + 10);
		}
		
		
		//Player
		if(!Player.getInstance().isAlive) {
			g.setColor(new Color(225, 150, 0));
            g.setFont(new Font("Arial", 1, 50));
            g.drawString("YOU LOSE!!", 300, (int)(MainPanel.DEFAULT_SIZE.getHeight()/2 + 25));
		} else {
			g.setColor(Player.getInstance().color);
			g.fillRect((int)Player.getInstance().x, (int)Player.getInstance().y,
					(int)Player.getInstance().width, (int)Player.getInstance().height);
		}
		
		//bullets
        g.setColor(Bullet.color);
		if(Enemy.getInstance().isAlive){
			
			Game.getInstance().bullets.forEach(bullet -> {
				if(bullet.isAlive){
					g.fillRect((int)bullet.x, (int)bullet.y,
							(int)bullet.width, (int)bullet.height);
				}
			});
        }
		
		
		//Grass
		g.setColor(Grass.getInstance().color);
		g.fillRect((int)Grass.getInstance().x, (int)Grass.getInstance().y,
				(int)Grass.getInstance().width, (int)Grass.getInstance().height);
	}
	
}
