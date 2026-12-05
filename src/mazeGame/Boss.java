package mazeGame;

import edu.princeton.cs.algs4.StdRandom;

/**
 * TODO
 * @author Alex Tra
 */
public class Boss extends Entity {
	
	public Boss(int hp, int stamina, int dmg, int[] coords) {
		super(hp, stamina, dmg, coords);
		this.iconURL = "src/srcUtil/boss.jpg";
		this.isVisible = true;
	}
	
	// TODO: SPECIAL ATKS
	public int attack(int dmg) {
		int rng = StdRandom.uniformInt(0, 101);
		int atkChance = 20;
		
		// Gives boss a 20% chance to "special attack"
		if (rng <= atkChance) {
			dmg *= 3;
		}
		
		return dmg;
	}
	
	public void defeat() {
		if (getHp() < 0) {
			setHp(0);
			// TODO: LOGIC FOR DELETING BOSS / ENDING GAME
		}
	}
	
	// TODO: IF IN HARD-MODE, ALLOW THE BOSS TO TRAVERSE THROUGH THE MAZE RANDOMLY
}
