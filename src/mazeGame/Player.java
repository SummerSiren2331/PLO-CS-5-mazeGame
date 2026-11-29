package mazeGame;

import edu.princeton.cs.algs4.ST;

/**
 * 
 * @author Alex Tra + Morgan Fidler
 */
public class Player extends PlayerCharacter {
	
	//private int[] inventory = new int[4];
	protected ST<Interactables, Integer> inventory = new ST<>();
	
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
		
		// Sets player inventory to be empty upon creation
		inventory.put(Interactables.SWORD, 0);
		inventory.put(Interactables.POTION, 0);
		inventory.put(Interactables.SPELLSCROLL, 0);
		inventory.put(Interactables.HELMET, 0);
		inventory.put(Interactables.TRAP, 0);
		
		if (inventory.get(Interactables.SWORD) > 0) setCanAtk(true);
		else setCanAtk(false);
	}
	
	public void useInteractable(Interactables item) {
		// Checks if any are in the inventory
		if (inventory.get(item) == 0) {
			System.out.println(String.format("Can't use item [ %s ]. None in inventory.", item));
		}
		
		// TODO: FIGURE OUT CODE FOR USING AN ITEM DEPENDING ON WHAT IT IS
		if (item == Interactables.SWORD) {
			// SHOULD THIS INCREASE DMG OR ONLY ALLOW THE PLAYER TO ATK IF THEY HAVE A SWORD IN THEIR INVENTORY???
		}
		
		if (item == Interactables.POTION) {
			setHp(getHp() + 1);
		}
		
		if (item == Interactables.SPELLSCROLL) {
			// TODO: FIGURE OUT HOW TO PASS IN MAZE FOR PLAYER
			//mazeGameControl.spellScrollSolve();
		}
		
		if (item == Interactables.HELMET) {
			// SHOULD THIS REMOVE X AMOUNT OF DMG FROM ENEMY IF ONE IS IN INVENTORY???
			// Multiply by 0.5x?
		}
		
		if (item == Interactables.TRAP) {
			
		}
		
		inventory.put(item, inventory.get(item) - 1);
	}

}
