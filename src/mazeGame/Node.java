package mazeGame;

import edu.princeton.cs.algs4.Queue;

/**
 * TODO: define a Node further
 * @author Alex Tra, Morgan Fidler
 */
public class Node {
	public Queue<PlayerCharacter> contents;
	public Palette color = Palette.WHITE;
	public int col;
	public int row;
	
	public Node(Queue<PlayerCharacter> contents, Palette color, int col, int row) {
		if (contents == null) {
			this.contents = null;
		} else this.contents = contents;
		if (color == null) {
			this.color = Palette.WHITE;
		} else this.color = color;
		
		this.col = col;
		this.row = row;
	}
	
	/*
	 * Returns the first instance of an Interactable
	 */
	public Interactables containsInteractable(int px, int py, Node[][] nodeMap) {
		// Create a copy to defend data
		Queue<Object> q = new Queue<>(); // Enqueue all objects in the contents array
		for (PlayerCharacter pc : nodeMap[px][py].contents) {
			q.enqueue(pc);
		}
		
		// Returns the first instance of an Interactable. Could be improved by returning an iterable.
		while (!q.isEmpty()) {
			if (q.peek() instanceof Interactables) {
				return (Interactables)q.dequeue();
			}
		}
		
		// If no interactable is present, return null.
		return null;
	}
}
