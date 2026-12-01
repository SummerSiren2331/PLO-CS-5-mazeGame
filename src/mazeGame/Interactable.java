package mazeGame;

import edu.princeton.cs.algs4.StdRandom;

/**
 * This entity may be rendered
 * @author - Morgan Fidler
 */
public class Interactable extends Entity {
	private final int rand;
	private Interactables i;
	
	public Interactable(int[] coords) {
		super(Integer.MAX_VALUE, 0, 0, coords); // 1hp, no stamina, no damage (cannot attack), coords
		this.rand = StdRandom.uniformInt(5); // 5 possible items in the enum, goes to 5 exclusive (0-4).
		if (this.rand != 4) {
			this.isVisible = true;
			i = Interactables.values()[rand];
		} else {
			i = Interactables.TRAP;
			this.isVisible = false;
		}
		setCanAtk(false);
	}

	public int getRand() {
		return rand;
	}

	public Interactables getI() {
		return i;
	}
	
	// TODO: Find a way to auto-interact with only traps- otherwise, use 'E' key to interact
}
