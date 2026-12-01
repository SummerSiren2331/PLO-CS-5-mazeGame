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
	//private static  oldIcon;
	private static Path playerPath = new Path();
	
	// Returns color based on enum (or is there a better way to do this?)
	public Color setColor(Palette p) {
		return new Color(255, 255, 255);
	}
	
	// Uses the spell scroll item
	protected static void spellScrollSolve(Maze maze) {
		int[] currentPlayerCoords = playerPath.path.peek();
		new Thread(() -> maze.solve(currentPlayerCoords, new int[] {maze.getCols() / 2, maze.getRows() / 2})).start();

		// TODO: decrease item count in inventory & check eligibility
		
		// FUNCTIONALITY CAN BE FOUND IN PLAYER CLASS
		// (Player object).useInteractable(Interactables.SPELLSCROLL);
	}
	
	/*
	 * Moves the enemies and redraws the frame each turn
	 */
	public static void makeTurn(double[] recievedCoords) { // check also: passOnCoords
		// TODO move all enemies closer to the player, doesn't have to always be the best path either. Let them be dumb.
		// This method is called AFTER the player makes their movements, and BEFORE the repaint
		// Use depth-first-search from current position to player's position?
		// Gives it path to player, but acts "dumb" by checking every possible path before "reaching" the player
		// i.e. it's slow? Also, we'd need to use an algorithm to find that path, because we only track them from the enemies starting positions.
		
		int height = (int) Math.round(500.0 / (mazeGameApp.maze.getRows() * 32.0)); // TODO: fix scaling issues
        int width = (int) Math.round(500.0 / (mazeGameApp.maze.getCols() * 32.0));
        
		// System.out.println(", Enemies have moved"); // DEBUG
		StdDrawEmbedded.restoreBackground(); // Restores the baked background image
		StdDrawEmbedded.picture(recievedCoords[0], recievedCoords[1], "src/srcUtil/test-delete.png", height, width);
		StdDrawEmbedded.show();
		
		// DEBUG
		// StdDrawEmbedded.circle(px + 0.5, py + 1.5, 0.5);
		// StdDrawEmbedded.show();
	}
	
	/*
	 * This method checks if movement in one of four pre-specified cardinal directions is allowed. 
	 * It will then perform the move logic.
	 * Then it will pass on the coordinates to the makeTurn method, which redraws the whole canvas and calls for movement on all enemies.
	 */
	public static void moveUp(PlayerCharacter pc) {
		int px = pc.coords[0];
		int py = pc.coords[1];
		boolean[][] boolArr = mazeGameApp.maze.north;
		boolean hasWall = boolArr[px][py]; // Does this coordinate have a wall to the north?
		
		if (!hasWall) { // If no wall, allow movement
			pc.coords[1] += 1;		py +=1; // Increments the local counter too
			System.out.println(", Movement allowed"); // DEBUG
			double[] passOnCoords = new double[] {px + 0.5, py + 0.5}; // centering the coordinates
			makeTurn(passOnCoords); // check also: recievedCoords
		}
		
		playerPath.addToPath(pc.coords); // Add this coordinate to the path object for the instance of PC
	}

	public static void moveDown(PlayerCharacter pc) {
		int px = pc.coords[0];
		int py = pc.coords[1];
		boolean[][] boolArr = mazeGameApp.maze.south;
		boolean hasWall = boolArr[px][py]; // Does this coordinate have a wall to the north?
		if (!hasWall) { // If no wall, allow movement
			pc.coords[1] -= 1;		py +=1; // Increments the local counter too
			System.out.println(", Movement allowed"); // DEBUG
			double[] passOnCoords = new double[] {px + 0.5, py + 0.5}; // centering the coordinates
			makeTurn(passOnCoords); // check also: recievedCoords
		}
		playerPath.addToPath(pc.coords);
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

			StdDrawEmbedded.circle(px - 0.5, py + 0.5, 0.5);
			StdDrawEmbedded.show();
			//repaint
			// TODO Movement logic: update coords of character then repaint. try to avoid unnecessary repainting
		}
		playerPath.addToPath(pc.coords);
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

			StdDrawEmbedded.circle(px + 1.5, py + 0.5, 0.5);
			StdDrawEmbedded.show();
			//repaint
			// TODO Movement logic: update coords of character then repaint. try to avoid unnecessary repainting
		}
		playerPath.addToPath(pc.coords);
	}
	*/
	
	/*
	 * Performs the logic to pick up an Interactable, add it to inventory, then returns what was picked up
	 */
	public static Interactables pickUpInteractable(Player pc) {
		int px = pc.coords[0];
		int py = pc.coords[1];
		// 
		Interactables item = mazeGameApp.nodeMap[px][py].containsInteractable(px, py, mazeGameApp.nodeMap);
		pc.inventory.put(item, pc.inventory.get(item) + 1);
		
		// might be better placed elsewhere
		if (pc.inventory.get(Interactables.SWORD) > 0) pc.setCanAtk(true);
		else pc.setCanAtk(false);
		
		return item;
	}
	
	public void useInteractable(Player pc, Interactables item) {
        // Checks if any are in the inventory
        if (pc.inventory.get(item) == 0) {
            System.out.println(String.format("Can't use item [ %s ]. None in inventory.", item));
        }

        if (item == Interactables.SWORD) {
            // SHOULD THIS INCREASE DMG OR ONLY ALLOW THE PLAYER TO ATK IF THEY HAVE A SWORD IN THEIR INVENTORY???

        }
        
        if (item == Interactables.POTION) {
            pc.setHp(pc.getHp() + 20); // make it so it does not go over max

            if (pc.getHp() > pc.getMaxHP()) {
                pc.setHp(pc.getMaxHP());
            }
        }

        if (item == Interactables.SPELLSCROLL) {
<<<<<<< HEAD
            //mazeGameApp.maze.solve(new int[] {mazeGameApp.cols / 2, mazeGameApp.rows / 2});
=======
            mazeGameApp.maze.solve(pc.coords, new int[] {mazeGameApp.cols / 2, mazeGameApp.rows / 2});
>>>>>>> 6c85f8839a176bba00d95062da4ba7e75da756df
            //mazeGameApp.maze.solve();
        }

        if (item == Interactables.HELMET) {
            // SHOULD THIS REMOVE X AMOUNT OF DMG FROM ENEMY IF ONE IS IN INVENTORY???
            // Multiply by 0.5x?
        }

        if (item == Interactables.TRAP) {

        }

        if (item == Interactables.POTION || item == Interactables.SPELLSCROLL) pc.inventory.put(item, pc.inventory.get(item) - 1);
    }
}
