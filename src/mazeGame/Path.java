package mazeGame;

import edu.princeton.cs.algs4.Stack;

/**
 * This class keeps track of the path of a character, it would be nice but not required to also track backtracking
 * @author Alex Tra
 */
public class Path {
	
	// TODO: FIND WAY TO GET CURRENT ROW AND COLUMN TO PUSH INTO STACK
	// Stack of Nodes instead of NodeMaps, use the coords of a nodemap and the coords of a player for functionality.
	Stack<int[]> path = new Stack<>();
	
	int currentRow;
	int currentCol;
	
	public void addToPath(int[] coords) {
		currentCol = coords[0];
		currentRow = coords[1];
		int[] currentPlayerCoords = {currentCol, currentRow};
		
		path.push(currentPlayerCoords);
	}
}
