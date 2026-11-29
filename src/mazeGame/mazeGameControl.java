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
	
	public static void makeTurn() {
		// TODO move all enemies closer to the player, doesn't have to always be the best path either. Let them be dumb.
		// This method is called AFTER the player makes their movements, and BEFORE the repaint
		mazeGameApp.lblCurrentTimer.setText(Integer.toString(mazeGameApp.player.coords[0]));
		System.out.println(", Enemies have moved");
	}
	
	public static void moveUp(PlayerCharacter pc) {
		int px = pc.coords[0];
		int py = pc.coords[1];
		boolean[][] boolArr = mazeGameApp.maze.north;
		boolean hasWall = boolArr[px][py]; // Does this coordinate have a wall to the north?
		if (!hasWall) { // If no wall, allow movement
			pc.coords[1] += 1;
			System.out.println(", Movement allowed");
			makeTurn();
			
			StdDrawEmbedded.circle(px + 1.5, py + 1.5, 0.5);
			StdDrawEmbedded.show();
			// TODO Movement logic: update coords of character then repaint. try to avoid unnecessary repainting
		}
	}
	public static void moveDown(PlayerCharacter pc) {
		int px = pc.coords[0];
		int py = pc.coords[1];
		boolean[][] boolArr = mazeGameApp.maze.south;
		boolean hasWall = boolArr[px][py]; // Does this coordinate have a wall to the north?
		if (!hasWall) { // If no wall, allow movement
			pc.coords[1] -= 1;
			System.out.println(", Movement allowed");
			makeTurn();
			StdDrawEmbedded.circle(px, py, 1);
			//repaint
			// TODO Movement logic: update coords of character then repaint. try to avoid unnecessary repainting
		}
	}
	public static void moveLeft(PlayerCharacter pc) {
		int px = pc.coords[0];
		int py = pc.coords[1];
		boolean[][] boolArr = mazeGameApp.maze.west;
		boolean hasWall = boolArr[px][py]; // Does this coordinate have a wall to the north?
		if (!hasWall) { // If no wall, allow movement
			pc.coords[0] -= 1;
			System.out.println(", Movement allowed");
			makeTurn();
			StdDrawEmbedded.circle(px, py, 1);
			//repaint
			// TODO Movement logic: update coords of character then repaint. try to avoid unnecessary repainting
		}
	}
	public static void moveRight(PlayerCharacter pc) {
		int px = pc.coords[0];
		int py = pc.coords[1];
		boolean[][] boolArr = mazeGameApp.maze.east;
		boolean hasWall = boolArr[px][py]; // Does this coordinate have a wall to the north?
		if (!hasWall) { // If no wall, allow movement
			pc.coords[0] += 1;
			System.out.println(", Movement allowed");
			makeTurn();
			StdDrawEmbedded.circle(px, py, 1);
			//repaint
			// TODO Movement logic: update coords of character then repaint. try to avoid unnecessary repainting
		}
	}
	
	public void pickUpInteractable(Player pc) {
		// TODO: FIGURE OUT HOW TO SEE IF CURRENT POSITION CONTAINS INTERACTABLE AND ADD TO INVENTORY
		// Use player.coords[0] and player.coords[1] for x/y coordinates, then check the nodemap for contents
		// If contents have a type of interactable, add to inventory
		
		int px = pc.coords[0];
		int py = pc.coords[1];
		Interactables item = mazeGameApp.nodeMap.containsInteractable(px, py, mazeGameApp.nodeMap);
		
		pc.inventory.put(item, pc.inventory.get(item) + 1);
		
		// might be better placed elsewhere
		if (pc.inventory.get(Interactables.SWORD) > 0) pc.setCanAtk(true);
		else setCanAtk(false);
	}
}
