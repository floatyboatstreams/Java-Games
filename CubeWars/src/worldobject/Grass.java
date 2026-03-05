package worldobject;

import java.awt.Color;

import gui.MainPanel;

public class Grass {
	
	private static Grass instance;
	public static Grass getInstance() {
		if(instance == null)
			instance = new Grass();
		return instance;
	}
	
	public double x = 0;
	public double y = MainPanel.DEFAULT_SIZE.getHeight() - 50;
	public double width = MainPanel.DEFAULT_SIZE.getWidth();
	public double height = 50;
	public Color color = new Color(0, 125, 0);
}
