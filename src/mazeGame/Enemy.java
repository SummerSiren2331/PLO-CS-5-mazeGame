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
	
	public Path findPathToPlayer(Maze maze, Player player) {
		return maze.solve(coords, player.coords);
	}
	
	public void move(Maze maze, Player player) {
		if (maze == null || player == null || player.coords == null) return;
		
		enemyPath = findPathToPlayer(maze, player);
		
		int[] top = enemyPath.path.peek();
		if (top != null && top[0] == coords[0] && top[1] == coords[1]) {
			enemyPath.path.pop();
		}
		
		if (!enemyPath.path.isEmpty()) {
			int[] step = enemyPath.path.pop();
			if (step != null && step.length >= 2) {
				coords = new int[] {step[0], step[1]};
			}
		}
	}
	
	// TODO FIND WAY TO GET PATH FROM SOLVE TO ENEMYPATH AND USE TO MOVE
	// give solve method another parameter of path object and push the results of
	// the solve to the path? then if it turns, pop the result?
}
