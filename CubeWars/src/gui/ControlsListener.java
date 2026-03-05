package gui;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import core.Game;
import worldobject.Enemy;
import worldobject.Player;

public class ControlsListener implements KeyListener {

	private static ControlsListener instance;
	public static ControlsListener getInstance() {
		if(instance == null)
			instance = new ControlsListener();
		return instance;
	}
	
	@Override
	public void keyPressed(KeyEvent e) {
		if(e.getKeyCode() == 87){ // W
			Player.getInstance().jump = true;
		}
		if(e.getKeyCode() == 65){ // A
			Player.getInstance().left = true;
		}
		if(e.getKeyCode() == 68){ // D
			Player.getInstance().right = true;
		}
		if(e.getKeyCode() == 32){ // SPACE
			Player.getInstance().isShooting = true;
		}
		if(e.getKeyCode() == 82){ // R
			Game.getInstance().bullets.clear();
			Player.getInstance().reset();
			Enemy.getInstance().reset();
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		if(e.getKeyCode() == 87){ // W
			Player.getInstance().jump = false;
		}
		if(e.getKeyCode() == 65){ // A
			Player.getInstance().left = false;
		}
		if(e.getKeyCode() == 68){ // D
			Player.getInstance().right = false;
		}
		if(e.getKeyCode() == 32){ // SPACE
			Player.getInstance().isShooting = false;
		}
	}
	
	@Override
	public void keyTyped(KeyEvent e) {}
	
}
