package mazeGame;

/**
 * This class defines a character object
 * @author Alex Tra + Morgan Fidler
 */
public class PlayerCharacter {
	private int hp = 1;
	private int stamina = 1;
	private int dmg = 1;
	protected int[] coords; // always COL first, then ROW
	
	private boolean canAtk = true;
	
	public PlayerCharacter(int hp, int stamina, int dmg) {
		this.hp = hp;
		this.stamina = stamina;
		this.dmg = dmg;
		this.coords = new int[] {0, 0}; // Always start at 0, 0, can modify with init of subclass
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
	
	// pass in subclass and get their dmg number?
	public void takeDmg(int dmg) {
		hp -= dmg;
	}
	
}
