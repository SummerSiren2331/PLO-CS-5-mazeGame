package mazeGame;

import edu.princeton.cs.algs4.ST;

/**
 * 
 * @author Alex Tra + Morgan Fidler
 */
public class Player extends PlayerCharacter {
	
	//private int[] inventory = new int[4];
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
