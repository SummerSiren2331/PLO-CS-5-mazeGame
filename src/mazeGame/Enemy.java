package mazeGame;

/**
 * Subclass of Entity that creates a basic
 * enemy that roams the maze using DFS from
 * its current position to the player's coordinates.
 * 
 * @author Alex Tra
 */
public class Enemy extends Entity {
	
	private Path enemyPath = new Path();

	public Enemy(int hp, int stamina, int dmg, int[] coords) {
		super(hp, stamina, dmg, coords);
		this.iconURL = "src/srcUtil/enemy.jpg";
		this.isVisible = true;
		
		// No longer puts enemy starting coords into stack, as it's not a history but a prophecy for how the enemy moves.
		// Only add starting coords to the Player path, as *that* is a history.
	}
	
	// TODO: Use movement modes so they're not always telepathically seeking the player.
	public Path findPathToPlayer() {
		if (this.enemyPath == null) return mazeGameApp.maze.solve(coords, mazeGameApp.player.coords);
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
			int[] step = this.enemyPath.path.peek();
			
			if (step[1] > coords[1] && !(mazeGameControl.isPathBlocked(new int[] {step[0], step[1]}))) {
				mazeGameControl.moveUp(this);
			}
			else if (step[1] < coords[1] && !(mazeGameControl.isPathBlocked(new int[] {step[0], step[1]}))) {
				mazeGameControl.moveDown(this);
			}
			else if (step[0] < coords[0] && !(mazeGameControl.isPathBlocked(new int[] {step[0], step[1]}))) {
				mazeGameControl.moveLeft(this);
			}
			else if (step[0] > coords[0] && !(mazeGameControl.isPathBlocked(new int[] {step[0], step[1]}))) {
				mazeGameControl.moveRight(this);
			}
			
			if (step[0] == coords[0] && step[1] == coords[1]) {
		        enemyPath.path.pop();
		    }

		}
	}
}
