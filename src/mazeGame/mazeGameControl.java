package mazeGame;

import edu.princeton.cs.algs4.Queue;

//import java.awt.Color;

/**
 * This class contains all the helper methods used by the app/GUI. For now, leave everything public
 * @author Morgan Fidler, Alex Tra
 */
public class mazeGameControl {
	//private static  oldIcon;
	
	/* Returns color based on enum (or is there a better way to do this?)
	public Color setColor(Palette p) {
		return new Color(255, 255, 255);
	}
	*/
	
	// Uses the spell scroll item
	protected static void spellScrollSolve(Maze maze) {
		int[] currentPlayerCoords = mazeGameApp.playerPath.path.peek();
		int[] targetCoords = new int[] {maze.getCols() / 2, maze.getRows() / 2};
		new Thread(() -> maze.solve(currentPlayerCoords, targetCoords)).start();

		// FUNCTIONALITY CAN BE FOUND IN PLAYER CLASS
		// (Player object).useInteractable(Interactables.SPELLSCROLL);
		
		Path solutionPath = maze.solve(currentPlayerCoords, targetCoords);
		// TODO: uncomment when enemy rendering issue is fixed // maze.drawPath(solutionPath);
	}
	
	/*
	 * Moves the enemies and redraws the frame each turn
	 */
	public static void makeTurn() { 
		// TODO move all enemies closer to the player, doesn't have to always be the best path either. Let them be dumb.
		// This method is called AFTER the player makes their movements, and BEFORE the repaint
		// Use depth-first-search from current position to player's position?
		// Gives it path to player, but acts "dumb" by checking every possible path before "reaching" the player
		// i.e. it's slow? Also, we'd need to use an algorithm to find that path, because we only track them from the enemies starting positions.
		Queue<Enemy> tempQ = new Queue<>();
		for (Entity entity : mazeGameApp.entityQ) {
			if (entity instanceof Enemy) {
				tempQ.enqueue((Enemy)entity);;
			}
		}
		
		Enemy tempE = new Enemy(100, 100, 10, null);
		while (!tempQ.isEmpty()) {
			tempE = (Enemy)tempQ.dequeue();
			tempE.move();
		}
	}

	/*
	 * Draws all entity icons at their current coordinates
	 */
	protected static void renderTurn() {
		int height = ((int) Math.round(500.0 / (mazeGameApp.maze.getRows() * 32.0))); // I have no idea why 32 specifically gives us perfect scaling
        int width = ((int) Math.round(500.0 / (mazeGameApp.maze.getCols() * 32.0))); // TODO: scaling broke again. Too large with small maze and too small with large maze
        // For this, the perfect maze size is 20.
        
		// System.out.println(", Enemies have moved"); // DEBUG
		StdDrawEmbedded.restoreBackground(); // Restores the baked background image
		
		// For each entity, if it's not an Interactable, draw it's icon at its coordinates
		for (Entity entity : mazeGameApp.entityQ) {
			
			if (!(entity instanceof Interactable)) {
				int[] eArr = new int[] {entity.coords[0], entity.coords[1]};
				StdDrawEmbedded.picture(eArr[0] + 0.5, eArr[1] + 0.5, entity.iconURL, height, width); // +0.5 for centering
				StdDrawEmbedded.show();
			} 
			
			else if (entity instanceof Interactable) {
				Interactable interact = (Interactable) entity; // Cast to use the subclass-specific getter
				if (!(interact.getRand() == 4)) { // Interactables use the index of their corresponding enum class to determine their type, 4 == trap
					int[] eArr = new int[] {entity.coords[0], entity.coords[1]};
					StdDrawEmbedded.picture(eArr[0] + 0.5, eArr[1] + 0.5, entity.iconURL, height, width);
					StdDrawEmbedded.show();
				}
			}
		}
		
		// DEBUG no icon
		// StdDrawEmbedded.circle(px + 0.5, py + 1.5, 0.5);
		// StdDrawEmbedded.show();
	}
	
	/*
	 * This method checks if movement in one of four pre-specified cardinal directions is allowed. 
	 * It will then perform the move logic on the provided Entity.
	 * Then it will add to the entity's path
	 * Will not update rendering- a separate call is required (renderTurn())
	 */
	public static void moveUp(Entity e) {
		int px = e.coords[0];
		int py = e.coords[1];
		boolean[][] boolArr = mazeGameApp.maze.north;
		boolean hasWall = boolArr[px][py]; // Does this coordinate have a wall to the north?
		
		// Check if enemy is blocking the path
		if (!hasWall) hasWall = isPathBlocked(new int[] {px, py + 1});
		
		if (!hasWall) { // If no wall, allow movement
			// Update nodeMap contents as well
			Node tempNode = mazeGameApp.nodeMap[px][py];
			for (Entity entity : tempNode.contents) {
				if (e.equals(entity)) {
					if (tempNode)
				}
			}
			
			e.coords[1] += 1;
			if (e instanceof Player) {
				mazeGameApp.playerPath.addToPath(e.coords); // Add this coordinate to the path object for the instance of Player
			}
			makeTurn();
			renderTurn();
			// System.out.println(", Movement allowed"); // DEBUG
		}
	}

	public static void moveDown(Entity e) {
		int px = e.coords[0];
		int py = e.coords[1];
		boolean[][] boolArr = mazeGameApp.maze.south;
		boolean hasWall = boolArr[px][py];
		
		if (!hasWall) hasWall = isPathBlocked(new int[] {px, py - 1});
		
		if (!hasWall) {
			e.coords[1] -= 1;
			if (e instanceof Player) {
				mazeGameApp.playerPath.addToPath(e.coords); // Add this coordinate to the path object for the instance of Player
			}
			makeTurn();
			renderTurn();
			// System.out.println(", Movement allowed"); // DEBUG
		}
	}
	public static void moveLeft(Entity e) {
		int px = e.coords[0];
		int py = e.coords[1];
		boolean[][] boolArr = mazeGameApp.maze.west;
		boolean hasWall = boolArr[px][py];
		
		if (!hasWall) hasWall = isPathBlocked(new int[] {px - 1, py});
		
		if (!hasWall) {
			e.coords[0] -= 1;
			if (e instanceof Player) {
				mazeGameApp.playerPath.addToPath(e.coords); // Add this coordinate to the path object for the instance of Player
			}
			makeTurn();
			renderTurn();
			// System.out.println(", Movement allowed"); // DEBUG
		}
	}
	public static void moveRight(Entity e) {
		int px = e.coords[0];
		int py = e.coords[1];
		boolean[][] boolArr = mazeGameApp.maze.east;
		boolean hasWall = boolArr[px][py];
		
		if (!hasWall) hasWall = isPathBlocked(new int[] {px + 1, py});

		if (!hasWall) {
			e.coords[0] += 1;
			if (e instanceof Player) {
				mazeGameApp.playerPath.addToPath(e.coords); // Add this coordinate to the path object for the instance of Player
			}
			makeTurn();
			renderTurn();
			// System.out.println(", Movement allowed"); // DEBUG
		}
	}
	
	/*
	 * Checks if the target coordinate is currently occupied by a non-interactable
	 */
	protected static boolean isPathBlocked(int[] targetCoords) {
		if (targetCoords == null) return true;
		if (targetCoords[0] > mazeGameApp.maze.getCols() || targetCoords[1] > mazeGameApp.maze.getRows()) return true;
			int px = targetCoords[0];
			int py = targetCoords[1];
			Node tempNode = mazeGameApp.nodeMap[px - 1][py - 1];
			
			if (tempNode.contents.isEmpty()) {
				return false;
			}
			for (Entity entity : tempNode.contents) {
				if (!(entity instanceof Interactable)) {
					return true; // If there is an enemy at the target node, there is a wall.
				}
			}
			return true;
		}
	
	/*
	 * Performs the logic to pick up an Interactable, add it to inventory, then returns what was picked up
	 */
	public static Interactables pickUpInteractable(Player e) {
		int px = e.coords[0];
		int py = e.coords[1];
		// 
		Interactables item = mazeGameApp.nodeMap[px][py].containsInteractable(px, py, mazeGameApp.nodeMap);
		e.inventory.put(item, e.inventory.get(item) + 1);
		
		// might be better placed elsewhere
		if (e.inventory.get(Interactables.SWORD) > 0) e.setCanAtk(true);
		else e.setCanAtk(false);
		
		return item;
	}
	
	public void useInteractable(Player e, Interactables item) {
        // Checks if any are in the inventory
        if (e.inventory.get(item) == 0) {
            System.out.println(String.format("Can't use item [ %s ]. None in inventory.", item));
        }

        if (item == Interactables.SWORD) {
            // SHOULD THIS INCREASE DMG OR ONLY ALLOW THE PLAYER TO ATK IF THEY HAVE A SWORD IN THEIR INVENTORY???

        }
        
        if (item == Interactables.POTION) {
            e.setHp(e.getHp() + 20); // make it so it does not go over max

            if (e.getHp() > e.getMaxHP()) {
                e.setHp(e.getMaxHP());
            }
        }

        if (item == Interactables.SPELLSCROLL) {
            Maze maze = mazeGameApp.maze; // Berevity's sake
            //maze.solve(e.coords, new int[] {maze.getCols() / 2, maze.getRows() / 2});
            //maze.drawPath(maze.solve(e.coords, new int[] {maze.getCols() / 2, maze.getRows() / 2}));
            spellScrollSolve(maze);
        }

        if (item == Interactables.HELMET) {
            // SHOULD THIS REMOVE X AMOUNT OF DMG FROM ENEMY IF ONE IS IN INVENTORY???
            // Multiply by 0.5x?
        	e.increaseDmgReduction(1);
        }

        if (item == Interactables.TRAP) {
        	// Never rendered until triggered. Because Interactables are considered es, we can choose whether to render them using the isVisible field
        	// 
        }

        if (item == Interactables.POTION || item == Interactables.SPELLSCROLL) e.inventory.put(item, e.inventory.get(item) - 1);
    }
}
