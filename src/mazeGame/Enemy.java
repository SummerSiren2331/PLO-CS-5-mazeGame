package mazeGame;

/**
 * TODO
 * @author Alex Tra
 */
public class Enemy extends Entity {
	
	private Path enemyPath = new Path();

	public Enemy(int hp, int stamina, int dmg, int[] coords) {
		super(hp, stamina, dmg, coords);
		this.iconURL = "src/srcUtil/enemy.jpg";
		
		// Puts starting coords into path stack
		enemyPath.addToPath(coords);
	}
	
	// TODO: Use movement modes so they're not always telepathically seeking the player.
	public Path findPathToPlayer() {
		if (this.enemyPath.isEmpty()) {
			return mazeGameApp.maze.solve(coords, mazeGameApp.player.coords);
		}
		else return this.enemyPath;
	}
	
	public void move() {
		if (mazeGameApp.player == null || mazeGameApp.player.coords == null) return;
		
		this.enemyPath = findPathToPlayer();
		if (this.enemyPath == null) return;
		if (this.enemyPath.isEmpty()) return;
		
		int[] front = enemyPath.path.peek();
		if (front != null && front[0] == coords[0] && front[1] == coords[1]) {
			this.enemyPath.path.pop();
		}
		
		if (!this.enemyPath.path.isEmpty()) {
			int[] step = this.enemyPath.path.pop();
			if (step != null && step.length >= 2 && !(mazeGameControl.isPathBlocked(new int[] {step[0], step[1]}))) {
				coords = new int[] {step[0], step[1]};
			}
		}
	}
}
