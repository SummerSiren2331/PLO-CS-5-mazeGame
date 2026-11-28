package mazeGame;

/**
 * TODO: define a Node further
 * @author Alex Tra, Morgan Fidler
 */
public class Node {
	public PlayerCharacter contents;
	public Palette color = Palette.WHITE;
	public int col;
	public int row;
	
	public Node(PlayerCharacter contents, Palette color, int col, int row) {
		if (contents == null) {
			this.contents = null;
		} else this.contents = contents;
		if (color == null) {
			this.color = Palette.WHITE;
		} else this.color = color;
		
		this.col = col;
		this.row = row;
	}
}
