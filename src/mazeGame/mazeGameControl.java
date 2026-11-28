package mazeGame;

import java.awt.Color;

/**
 * This class contains all the helper methods used by the app/GUI. For now, leave everything public
 * @author Morgan Fidler, Alex Tra
 */
public class mazeGameControl {
	// TODO: First, plan how to control character movement
	// USE KEYLISTENER FROM SWING??
	// POTENTIALLY.
	
	// Returns color based on enum (or is there a better way to do this?)
	public Color setColor(Palette p) {
		return new Color(255, 255, 255);
	}
	
	// Uses the spell scroll item
	protected static void spellScrollSolve(Maze maze) {
		new Thread(() -> maze.solve()).start();
		// TODO: decrease item count in inventory & check eligibility
		
		// FUNCTIONALITY CAN BE FOUND IN PLAYER CLASS
		// (Player object).useInteractable(Interactables.SPELLSCROLL);
	}
	
	protected static void moveUp(PlayerCharacter pc) {
		if (!(mazeGameApp.maze.north[pc.coords[0]] [pc.coords[1]])) {
			pc.coords[1] += 1;
			// Movement logic: update coords of character then repaint. try to avoid unnecessary repainting
		}
	}
	protected static void moveDown(PlayerCharacter pc) {
		if (!(mazeGameApp.maze.south[pc.coords[0]] [pc.coords[1]])) {
			pc.coords[1] -= 1;
		}
	}
	protected static void moveLeft(PlayerCharacter pc) {
		if (!(mazeGameApp.maze.west[pc.coords[0]] [pc.coords[1]])) {
			pc.coords[0] -= 1;
		}
	}
	protected static void moveRight(PlayerCharacter pc) {
		if (!(mazeGameApp.maze.east[pc.coords[0]] [pc.coords[1]])) {
			pc.coords[0] += 1;
		}
	}
}
