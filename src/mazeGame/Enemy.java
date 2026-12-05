package mazeGame;

/**
 * TODO
 * @author Alex Tra
 */
public class Enemy extends Entity {
	
	private Path enemyPath = new Path();

	public Enemy(int hp, int stamina, int dmg, int[] coords) {
		super(hp, stamina, dmg, coords);
		
		// Puts starting coords into path stack
		enemyPath.addToPath(coords);
	}
	
	// TODO: Use movement modes so they're not always telepathically seeking the player.
	public Path findPathToPlayer() {
		return mazeGameApp.maze.solve(coords, mazeGameApp.player.coords);
	}
	
	public void move() {
		if (mazeGameApp.player == null || mazeGameApp.player.coords == null) return;
		
		enemyPath = findPathToPlayer();
		
		int[] top = enemyPath.path.peek();
		if (top != null && top[0] == coords[0] && top[1] == coords[1]) {
			enemyPath.path.dequeue();
		}
		
		if (!enemyPath.path.isEmpty()) {
			int[] step = enemyPath.path.dequeue();
			if (step != null && step.length >= 2) {
				coords = new int[] {step[0], step[1]};
			}
		}
	}
	
	// TODO FIND WAY TO GET PATH FROM SOLVE TO ENEMYPATH AND USE TO MOVE
	// give solve method another parameter of path object and push the results of
	// the solve to the path? then if it turns, pop the result?
}
