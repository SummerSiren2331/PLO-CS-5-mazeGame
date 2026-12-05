package mazeGame;

import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.StdRandom;

/**
 * TODO: RNG spawn
 * @author Alex Tra, Morgan Fidler
 */
public class Node {
	public Queue<Entity> contents;
	public Palette color = Palette.WHITE;
	public int col;
	public int row;
	
	public Node(Queue<Entity> contents, Palette color, int col, int row) {
		if (contents == null) {
			this.contents = new Queue<>();
		} else this.contents = contents;
		if (color == null) {
			this.color = Palette.WHITE;
		} else this.color = color;
		
		this.col = col;
		this.row = row;
		
		// TODO: Implement RNG for 5% entity spawn chance, then create a probability table for whether it's an enemy or interactable.
		// Entities of type Interactable already handle the RNG for determining their type upon creation.
		// For the boss, skip over the top-right (very last coordinate indices) or center (more complex math, but makes more sense) and guarantee a boss spawn.
		int rng = StdRandom.uniformInt(0, 100); 		// Random number between 0 and 100 (exclusive)
		int entityRNG = StdRandom.uniformInt(0, 100);	// Random number between 0 and 100 (exclusive)
		int spawnChance = 5;							// 5% chance to spawn an entity
		int entityEnemyChance = 50;						// Sets chance of entity being an enemy at 50%, other 50% for interactable
		
		// Gets a random row and col between 1 and the maze's max rows/cols
		int randomCol = StdRandom.uniformInt(1, mazeGameApp.cols + 1);
		int randomRow = StdRandom.uniformInt(1, mazeGameApp.rows + 1);
		
		// if rng is within the 5 percent, run this block
		if (rng < spawnChance) {
			// if entityRNG aligns with making entity an enemy
			if (entityRNG < entityEnemyChance) {
				// 0 clue how players (or entities in general) are spawned in the game
				// add more logic for spawning where needed
				this.contents.enqueue(new Enemy(10, 10, 10, new int[] {randomCol, randomRow}));
			}
			else if (entityRNG > entityEnemyChance) {
				this.contents.enqueue(new Interactable(new int[] {randomCol, randomRow}));
			}
		}
		
		// Sets boss coords to be somewhere between close to the center to the edge (avoiding the very top right corner)
		int bossRandomCol = StdRandom.uniformInt((mazeGameApp.cols / 2) + 1, mazeGameApp.cols - 1);
		int bossRandomRow = StdRandom.uniformInt((mazeGameApp.rows / 2) + 1, mazeGameApp.rows - 1);
		//contents.enqueue(new Boss(200, 10, 20, new int[] {bossRandomCol, bossRandomRow}));
	}
	
	/*
	 * Returns the first instance of an Interactable
	 */
	public Interactables containsInteractable(int px, int py, Node[][] nodeMap) {
		// Create a copy to defend data
		Queue<Object> q = new Queue<>(); // Enqueue all objects in the contents array
		for (Entity pc : nodeMap[px][py].contents) {
			q.enqueue(pc);
		}
		
		// Returns the first instance of an Interactable. Could be improved by returning an iterable.
		/*
		while (!q.isEmpty()) {
			if (q.peek() instanceof Interactables) {
				return (Interactables)q.dequeue();
			}
		}
		*/
		
		for (Object e : q) {
			if (e instanceof Interactable) {
				Interactable item = (Interactable) e;
				
				return item.getI();
			}
		}
		
		// If no interactable is present, return null.
		return null;
	}
}
