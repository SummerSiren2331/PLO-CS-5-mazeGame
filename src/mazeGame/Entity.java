package mazeGame;

/**
 * This class defines a character object
 * @author Alex Tra + Morgan Fidler
 */
public class Entity {
	private int hp = 1;
	private int stamina = 1;
	private int dmg = 1;
	private int dmgReduction = 0;
	protected int[] coords = new int[] {1, 1}; // always COL first, then ROW. Always start at 1,1 as the maze uses a wall of cells for a border
	protected boolean isVisible;
	protected String iconURL = "src/srcUtil/default.jpg";
	
	private boolean canAtk = true;
	
	public Entity(int hp, int stamina, int dmg, int[] coords) {
		this.hp = hp;
		this.stamina = stamina;
		this.dmg = dmg;
		this.isVisible = false;
		
		if (coords == null) {
			this.coords = new int[] {1, 1};
		} else this.coords = coords; 
		// add a field for an entity icon, set it to private and set it to a default texture. When creating the subclass, use protected .setIcon(img/url.jpg) to set proper icon
	}

	public int getHp() {
		return hp;
	}

	public int getStamina() {
		return stamina;
	}
	
	public int getDmg() {
		return dmg;
	}
	
	public boolean isCanAtk() {
		return canAtk;
	}

	public void setHp(int hp) {
		this.hp = hp;
	}

	public void setCanAtk(boolean canAtk) {
		this.canAtk = canAtk;
	}
	
	public void increaseDmgReduction(int dmgReductionAmt) {
		this.dmgReduction += dmgReductionAmt;
	}

	// pass in subclass and get their dmg number?
	public void takeDmg(int dmg) {
		hp -= (dmg - this.dmgReduction);
	}
	
}
