package mazeGame;

import edu.princeton.cs.algs4.ST;

/**
 * Subclass of Entity that creates a controllable
 * player that can navigate through the maze and interact
 * with interactables and enemies in the maze.
 * 
 * @author Alex Tra + Morgan Fidler
 */
public class Player extends Entity {
	protected ST<Interactables, Integer> inventory = new ST<>();
	private int maxHP;
	
	/*
	// SWORD, POTION, SPELLSCROLL, HELMET, TRAP
	int swordIndex = 0;
	int potionIndex = 1;
	int spellIndex = 2;
	int helmetIndex = 3;
	int trapIndex = 4;
	*/
	public Player(int hp, int stamina, int dmg, int[] coords) {
		super(hp, stamina, dmg, coords);
		this.iconURL = "src/srcUtil/player.jpg";
		this.isVisible = true;
		maxHP = hp;
		
		// Sets player inventory to be empty upon creation
		inventory.put(Interactables.SWORD, 0);
		inventory.put(Interactables.POTION, 0);
		inventory.put(Interactables.SPELLSCROLL, 0);
		inventory.put(Interactables.HELMET, 0);
		inventory.put(Interactables.TRAP, 0);
		
		if (inventory.get(Interactables.SWORD) > 0) setCanAtk(true);
		else setCanAtk(false);
	}

	public int getMaxHP() {
		return maxHP;
	}

}
