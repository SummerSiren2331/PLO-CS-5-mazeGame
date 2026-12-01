package mazeGame;

/**
 * TODO
 * @author Alex Tra
 */
public class Enemy extends PlayerCharacter {
	
	private Path enemyPath = new Path();

	public Enemy(int hp, int stamina, int dmg, int[] coords) {
		super(hp, stamina, dmg, coords);
		
		// Puts starting coords into path stack
		enemyPath.addToPath(coords);
	}
	
	public void findPathToPlayer(Maze maze, Player player) {
		maze.solve(coords, player.coords);
	}
	
	// TODO FIND WAY TO GET PATH FROM SOLVE TO ENEMYPATH AND USE TO MOVE
	// give solve method another parameter of path object and push the results of
	// the solve to the path? then if it turns, pop the result?
}
