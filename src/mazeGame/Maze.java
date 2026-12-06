package mazeGame;

import edu.princeton.cs.algs4.SET;

import edu.princeton.cs.algs4.StdRandom;

/******************************************************************************
 *  Compilation:  javac Maze.java
 *  Execution:    java Maze.java cols rows
 *  Dependencies: StdDraw.java
 *
 *  Generates a perfect rows-by-rows maze using depth-first search with a stack.
 *
 *  % java Maze 16 16
 *
 *  % java Maze 32 18
 *
 *  Note: this program generalizes nicely to finding a random tree
 *        in a graph.
 *
 ******************************************************************************/
/*
 * @author Robert Sedgewick
 * @author Kevin Wayne
 * @author Morgan Fidler [Modification] to allow for embed support in windowbuilder projects
 */
public class Maze {
    private final int cols, rows;   // dimension of maze
    protected boolean[][] north;      // is there a wall to north of cell (col, row)
    protected boolean[][] east;
    protected boolean[][] south;
    protected boolean[][] west;
    private boolean[][] visited;
    private boolean isDone = false;
    Node[][] nodeMap;

    public Maze(int cols, int rows, Node[][] nodeMap) {
    	this.nodeMap = nodeMap;
        this.cols = cols;
        this.rows = rows;
        int height = 500;
        int width = (int) Math.round(1.0 * height * cols / rows);
        StdDrawEmbedded.setCanvasSize(width, height);

        StdDrawEmbedded.setXscale(0, cols + 2);
        StdDrawEmbedded.setYscale(0, rows + 2);
        init();
        generate();
    }

    private void init() {
        // initialize border cells as already visited
        visited = new boolean[cols + 2][rows + 2];
        for (int col = 0; col < cols + 2; col++) {
            visited[col][0] = true;
            visited[col][rows + 1] = true;
        }
        for (int row = 0; row < rows + 2; row++) {
            visited[0][row] = true;
            visited[cols + 1][row] = true;
        }


        // initialize all walls as present
        north = new boolean[cols + 2][rows + 2];
        east = new boolean[cols + 2][rows + 2];
        south = new boolean[cols + 2][rows + 2];
        west = new boolean[cols + 2][rows + 2];
        for (int col = 0; col < cols + 2; col++) {
            for (int row = 0; row < rows + 2; row++) {
                north[col][row] = true;
                east[col][row] = true;
                south[col][row] = true;
                west[col][row] = true;
            }
        }
    }


    // generate the maze
    private void generate(int col, int row) {
        visited[col][row] = true;

        // while there is an unvisited neighbor
        while (!visited[col][row + 1] || !visited[col + 1][row]
                                      || !visited[col][row - 1] || !visited[col - 1][row]) {

            // pick random neighbor (could use Knuth's trick instead)
            while (true) {
                double r = StdRandom.uniformInt(4);
                if (r == 0 && !visited[col][row + 1]) {
                    north[col][row] = false;
                    south[col][row + 1] = false;
                    generate(col, row + 1);
                    break;
                }
                else if (r == 1 && !visited[col + 1][row]) {
                    east[col][row] = false;
                    west[col + 1][row] = false;
                    generate(col + 1, row);
                    break;
                }
                else if (r == 2 && !visited[col][row - 1]) {
                    south[col][row] = false;
                    north[col][row - 1] = false;
                    generate(col, row - 1);
                    break;
                }
                else if (r == 3 && !visited[col - 1][row]) {
                    west[col][row] = false;
                    east[col - 1][row] = false;
                    generate(col - 1, row);
                    break;
                }
            }
        }
    }

    // generate the maze starting from lower left
    private void generate() {
        generate(1, 1);


        // delete some random walls
        for (int i = 0; i < rows; i++) {
            int col = 1 + StdRandom.uniformInt(cols - 1);
            int row = 1 + StdRandom.uniformInt(rows - 1);
            north[col][row] = false;
            south[col][row + 1] = false;
        }

        // add some random walls
        /*
        for (int i = 0; i < cols; i++) {
            int col = cols / 2 + StdRandom.uniformInt(cols / 2);
            int row = rows / 2 + StdRandom.uniformInt(rows / 2);
            east[col][row] = west[col + 1][row] = true;
        }*/

    }


    // solve the maze using depth-first search
    private void solve(int col, int row, int[] targetCoords) {
        if (isDone) return;
        if (col == 0 || row == 0 || col == cols + 1 || row == rows + 1) return;
        if (visited[col][row]) return;
        visited[col][row] = true;

        StdDrawEmbedded.setPenColor(StdDrawEmbedded.BLUE);
        StdDrawEmbedded.filledCircle(col + 0.5, row + 0.5, 0.25);
        StdDrawEmbedded.show();
        //StdDrawEmbedded.pause(250);

        // reached middle
        //if (col == cols / 2 && row == rows / 2) isDone = true;
        
        // reached target
        if (col == targetCoords[0] && row == targetCoords[1]) isDone = true;

        if (!north[col][row]) solve(col, row + 1, targetCoords);
        if (!east[col][row]) solve(col + 1, row, targetCoords);
        if (!south[col][row]) solve(col, row - 1, targetCoords);
        if (!west[col][row]) solve(col - 1, row, targetCoords);

        if (isDone) return;

        StdDrawEmbedded.setPenColor(StdDrawEmbedded.GRAY);
        StdDrawEmbedded.filledCircle(col + 0.5, row + 0.5, 0.25);
        StdDrawEmbedded.show();
        //StdDrawEmbedded.pause(250);
    }

    // solve the maze starting from the start state
    public Path solve(int[] currentCoords, int[] targetCoords) {
        for (int col = 1; col <= cols; col++)
            for (int row = 1; row <= rows; row++)
                visited[col][row] = false;
        isDone = false;
        
        if (currentCoords == null || 
        	targetCoords == null ||
        	currentCoords.length < 2 ||
        	targetCoords.length < 2) {
        	return null;
        }
        
        boolean[][] selfVisited = new boolean[cols + 2][rows + 2];
        return findPath(currentCoords[0], currentCoords[1], targetCoords, selfVisited);
        // Finds path from player start position
        //solve(currentCoords[0], currentCoords[1], targetCoords);
    }
    
    private Path findPath(int col, int row, int[] targetCoords, boolean[][] visited) {
    	if (col <= 0 || row <= 0 || col > cols || row > rows) return null;
    	if (visited[col][row]) return null;
    	
    	
    	visited[col][row] = true;
    	
    	if (col == targetCoords[0] && row == targetCoords[1]) {
    		Path found = new Path();
    		found.addToPath(new int[] {col, row});
    		return found;
    	}
    	
    	int[][] directions = {
    			{0, 1}, // North
    			{1, 0}, // East
    			{0, -1}, // South
    			{-1, 0} // West
    	};
    	
    	boolean[] blocked = {
    			north[col][row],
    			east[col][row],
    			south[col][row],
    			west[col][row]
    	};
    	
    	for (int i = 0; i < 4; i++) {
    		if (!blocked[i]) {
    			Path path = findPath(col + directions[i][0], row + directions[i][1], targetCoords, visited);
    			if (path != null) {
    				path.addToPath(new int[] {col, row});
    				return path;
    			}
    		}
    	}
    	return null;
    }
    
    
    public void drawPath(Path path) {
    	if (path == null || path.path == null) {
    		return;
    	}

        StdDrawEmbedded.setPenColor(StdDrawEmbedded.BLUE);
        for (int[] coord : path.path) {
            if (coord != null && coord.length >= 2) {
                StdDrawEmbedded.filledCircle(coord[0] + 0.5, coord[1] + 0.5, 0.2);
            }
        }
        
    	StdDrawEmbedded.show();
    }
    

    // draw the maze
    public void draw() {
        // Drawing the circle on the top-right now (greatest indices)
        StdDrawEmbedded.setPenColor(StdDrawEmbedded.RED);
        StdDrawEmbedded.filledCircle(cols + 0.5, rows + 0.5, 0.375);
        StdDrawEmbedded.filledCircle(1.5, 1.5, 0.375);

        StdDrawEmbedded.setPenColor(StdDrawEmbedded.BLACK);
        for (int col = 1; col <= cols; col++) {
            for (int row = 1; row <= rows; row++) {
                if (south[col][row]) StdDrawEmbedded.line(col, row, col + 1, row);
                if (north[col][row]) StdDrawEmbedded.line(col, row + 1, col + 1, row + 1);
                if (west[col][row]) StdDrawEmbedded.line(col, row, col, row + 1);
                if (east[col][row]) StdDrawEmbedded.line(col + 1, row, col + 1, row + 1);
            }
        }
    }

	public int getCols() {
		return cols;
	}

	public int getRows() {
		return rows;
	}

	public boolean[][] getVisited() {
		return visited;
	}


    // a test client
    /*
    public static void main(String[] args) {
        int cols = 10;
        int rows = 10;
        Maze maze = new Maze(cols, rows);
        StdDraw.enableDoubleBuffering();
        maze.draw();
        maze.solve();
    }*/
    
    
    
}