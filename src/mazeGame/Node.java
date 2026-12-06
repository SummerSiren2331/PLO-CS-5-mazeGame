package mazeGame;

import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.ST;
import edu.princeton.cs.algs4.StdRandom;

/**
 * TODO: RNG spawn
 * 
 * Class that's used to hold information regarding its
 * coordinates and the contents within each Node grid such
 * as the player, enemies, and interactables.
 * 
 * @author Alex Tra, Morgan Fidler
 */
public class Node {
	public ST<Integer, Entity> contents;
	public Palette color = Palette.WHITE;
	public int col;
	public int row;
	
	public Node(ST<Integer, Entity> contents, Palette color, int col, int row) {
		if (contents == null) {
			this.contents = new ST<Integer, Entity>();
		} else this.contents = contents;
		if (color == null) {
			this.color = Palette.WHITE;
		} else this.color = color;
		
		this.col = col;
		this.row = row;
		
		// After all Node information is populated, THEN run the logic to spawn entity.
		spawnEntity();
		
		// Sets boss coords to be somewhere between close to the center to the edge (avoiding the very top right corner)
		int bossRandomCol = StdRandom.uniformInt((mazeGameApp.cols / 2) + 1, mazeGameApp.cols - 1);
		int bossRandomRow = StdRandom.uniformInt((mazeGameApp.rows / 2) + 1, mazeGameApp.rows - 1);
		//contents.enqueue(new Boss(200, 10, 20, new int[] {bossRandomCol, bossRandomRow}));
	}

	private void spawnEntity() {
		// TODO: Implement RNG for 5% entity spawn chance, then create a probability table for whether it's an enemy or interactable.
		// Entities of type Interactable already handle the RNG for determining their type upon creation.
		// For the boss, skip over the top-right (very last coordinate indices) or center (more complex math, but makes more sense) and guarantee a boss spawn.
		int rng = StdRandom.uniformInt(0, 100); 		// Random number between 0 and 100 (exclusive)
		int entityRNG = StdRandom.uniformInt(0, 100);	// Random number between 0 and 100 (exclusive)
		int spawnChance = 5;							// 5% chance to spawn an entity
		int entityEnemyChance = 50;						// Sets chance of entity being an enemy at 50%, other 50% for interactable
		
		// Removed: spawning on a random tile. The spawn logic happens randomly per each tile already, and the reference 
		// for an entity MUST be held in the tile it occupies according to its coordinates.
		
		// if rng is within the 5 percent, run this block
		if (rng < spawnChance) {
			// if entityRNG aligns with making entity an enemy
			if (entityRNG < entityEnemyChance) {
				// 0 clue how players (or entities in general) are spawned in the game
				// add more logic for spawning where needed
				int n = 0;
				while (n < 31) {
					if (this.contents.get(n) == null) {
						this.contents.put(n, new Enemy(10, 10, 10, new int[] {this.col + 1, this.row + 1}));
						break;
					}
					n++;
				}
				
			}
			else if (entityRNG > entityEnemyChance) {
				int n = 0;
				while (n < 31) {
					if (this.contents.get(n) == null) {
						this.contents.put(n, new Interactable(new int[] {this.col + 1, this.row + 1}));
						break;
					}
					n++;
				}
			}
		}
	}
	
	/*
	 * Returns the first instance of an Interactable's enum type "Interactables"
	 */
	public Interactables containsInteractable(int px, int py, Node[][] nodeMap) {
		// Create a copy to defend data
		Queue<Object> q = new Queue<>(); // Enqueue all objects in the contents array
		ST<Integer, Entity> contents = nodeMap[px][py].contents;
		for (Integer i : contents) {
			q.enqueue(nodeMap[px][py].contents.get(i));
		}
		
		// Returns the first instance of an Interactable. Could be made better by returning an iterable.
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
