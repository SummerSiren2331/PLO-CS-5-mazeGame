package mazeGame;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.border.EmptyBorder;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.ST;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import java.awt.FlowLayout;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.JLabel;
import javax.swing.JButton;

/**
 * This is the main app/GUI of the game
 * @author Morgan Fidler
 */
public class mazeGameApp extends JFrame {
	
	protected static int windowWidth = 960;
	protected static int windowHeight = 540;

	protected static final long serialVersionUID = 1L;
	protected static JPanel mazeGame;
	protected static JPanel mazePanel;
	
	protected static int cols = 20;
	protected static int rows = 20;
	
	protected static JLabel lblRecordTimer = new JLabel("recordTime");
	protected int recordTime = 0; // update only if current time is LESS THAN record OR if record = 0.
	protected static JLabel lblCurrentTimer = new JLabel("currentTime");
	protected int currentTime = 0; // use nanotime and update every second
	
	protected static Maze maze;
	protected static Node[][] nodeMap;
	protected static Player player = new Player(100, 100, 5, null);
	protected static Path playerPath = new Path();
	public static Queue<Entity> entityQ = new Queue<>();
	
	protected static long start;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
	    EventQueue.invokeLater(() -> {
	        try {
	            mazeGameApp frame = new mazeGameApp();
	            frame.setVisible(true);
	            frame.initMaze();
	            
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    });
	    
	    int BILLION = 1_000_000_000;
	    start = System.nanoTime();
	    // TODO: implement time tracking
	}

	/**
	 * Create the frame.
	 */
	public mazeGameApp() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, windowWidth, windowHeight);
		mazeGame = new JPanel();
		mazeGame.setLayout(new BorderLayout(0, 0));
		mazeGame.setPreferredSize(new Dimension(500, 500));
		mazeGame.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(mazeGame);
		mazeGame.setFocusable(true);

		mapControls(); // TODO: Create a settings file
		
		// create all the panels and such
		JPanel settingsPanel = new JPanel();
		mazeGame.add(settingsPanel, BorderLayout.WEST);
		settingsPanel.setLayout(new GridLayout(4, 4, 0, 0));
		
		JPanel timerPanel = new JPanel();
		timerPanel.setPreferredSize(new Dimension(420, 135));
		timerPanel.setSize(new Dimension(420, 80));
		settingsPanel.add(timerPanel);
		timerPanel.setLayout(new BorderLayout(0, 0));
		
		lblCurrentTimer = new JLabel("currentTime");
		lblCurrentTimer.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblCurrentTimer.setHorizontalAlignment(SwingConstants.CENTER);
		timerPanel.add(lblCurrentTimer, BorderLayout.NORTH);
		
		lblRecordTimer = new JLabel("recordTime");
		lblRecordTimer.setHorizontalAlignment(SwingConstants.CENTER);
		lblRecordTimer.setFont(new Font("Tahoma", Font.BOLD, 24));
		timerPanel.add(lblRecordTimer, BorderLayout.SOUTH);
		
		JLabel lblTime = new JLabel("<html>00:00<br>00:00</html>");
		lblTime.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblTime.setHorizontalAlignment(SwingConstants.CENTER);
		timerPanel.add(lblTime, BorderLayout.CENTER);
		
		JPanel algsPanel = new JPanel();
		algsPanel.setPreferredSize(new Dimension(420, 135));
		FlowLayout fl_algsPanel = (FlowLayout) algsPanel.getLayout();
		fl_algsPanel.setAlignment(FlowLayout.LEFT);
		settingsPanel.add(algsPanel);
		
		JCheckBox alg1ChkBox = new JCheckBox("DFS ");
		alg1ChkBox.setVerticalAlignment(SwingConstants.TOP);
		alg1ChkBox.setFont(new Font("Tahoma", Font.PLAIN, 12));
		algsPanel.add(alg1ChkBox);
		
		JCheckBox alg2ChkBox = new JCheckBox("BFS");
		alg2ChkBox.setVerticalAlignment(SwingConstants.TOP);
		alg2ChkBox.setFont(new Font("Tahoma", Font.PLAIN, 12));
		algsPanel.add(alg2ChkBox);
		
		JPanel controlPanel = new JPanel();
		controlPanel.setPreferredSize(new Dimension(420, 135));
		FlowLayout fl_controlPanel = (FlowLayout) controlPanel.getLayout();
		fl_controlPanel.setAlignment(FlowLayout.LEFT);
		settingsPanel.add(controlPanel);
		
		JCheckBox swordChkBox = new JCheckBox("Attack without Sword?");
		swordChkBox.setVerticalAlignment(SwingConstants.TOP);
		swordChkBox.setFont(new Font("Tahoma", Font.PLAIN, 12));
		controlPanel.add(swordChkBox);
		
		JCheckBox pathChkBox = new JCheckBox("Show path to start");
		pathChkBox.setVerticalAlignment(SwingConstants.TOP);
		pathChkBox.setFont(new Font("Tahoma", Font.PLAIN, 12));
		controlPanel.add(pathChkBox);
		
		JPanel initPanel = new JPanel();
		FlowLayout fl_initPanel = (FlowLayout) initPanel.getLayout();
		fl_initPanel.setAlignment(FlowLayout.LEFT);
		settingsPanel.add(initPanel);
		
		JButton btnGenerate = new JButton("GENERATE \nMAZE");
		btnGenerate.setPreferredSize(new Dimension(420, 115));
		btnGenerate.setFont(new Font("Tahoma", Font.BOLD, 44));
		// btnGenerate.addActionListener(e -> initMaze()); // TODO: make it so the old maze is done away with or set to invisible
		initPanel.add(btnGenerate);
		
		mazePanel = new JPanel();
		mazePanel.setLayout(new BorderLayout());
		mazeGame.add(mazePanel, BorderLayout.CENTER);
	}

	/*
	 * Controls should be mapped in the GUI method for focus reasons
	 * This method only maps out controls, the actual functions are found in the control class
	 */
	private void mapControls() {
		// For control handling: map inputs to specific actions
		InputMap inputMap = mazeGame.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
		ActionMap actionMap = mazeGame.getActionMap();

		// Theoretically, we could load binding values from a settings file
		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_W, 0), "moveUp");
		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_UP, 0), "moveUp");

		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_S, 0), "moveDown");
		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_DOWN, 0), "moveDown");

		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_A, 0), "moveLeft");
		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0), "moveLeft");

		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_D, 0), "moveRight");
		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0), "moveRight");

		// define the actions
		actionMap.put("moveUp", new AbstractAction() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	// System.out.println("W KEY DETECTED");
		    	mazeGameControl.moveUp(player);
		    }
		});
		actionMap.put("moveDown", new AbstractAction() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	// System.out.println("S KEY DETECTED");
		        mazeGameControl.moveDown(player);
		    }
		});
		actionMap.put("moveLeft", new AbstractAction() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	// System.out.println("A KEY DETECTED");
		        mazeGameControl.moveLeft(player);
		    }
		});
		actionMap.put("moveRight", new AbstractAction() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        mazeGameControl.moveRight(player);
		        // System.out.println("D KEY DETECTED");
		    }
		});
	}

	/*
	 * Initializes a maze game
	 */
	private void initMaze() {
		// Initialize entity tracking
		entityQ = new Queue<Entity>();
	    player = new Player(100, 100, 5, null);
	    entityQ.enqueue(player);
		playerPath = new Path();
		
		// Initialize maze layout
	    nodeMap = new Node[cols][rows];
	    for (int i = 0; i < cols; i++) {
	    	for (int j = 0; j < rows; j++) {
	    		nodeMap[i][j] = new Node(null, null, i, j);
	    		
	    		// Check contents and if present, add them to the entity queue
	    		checkContents(i, j);
	    	}
	    }
	    maze = new Maze(cols, rows, nodeMap);
	    
	    // Embed the maze panel
	    mazePanel.add(StdDrawEmbedded.getDrawPanel(), BorderLayout.CENTER);
	    mazePanel.revalidate();
	    mazePanel.repaint();
	    
	    // Draw the maze
	    StdDrawEmbedded.enableDoubleBuffering();
	    maze.draw();
	    StdDrawEmbedded.saveBackground();
	    StdDrawEmbedded.show();
	    mazeGameControl.renderTurn();
	    // mazeGameControl.spellScrollSolve(maze); // Remove before shipping, use only to use the scroll
	}

	/*
	 * Checks the contents of an individual node and adds them to the queue of entities
	 */
	private static void checkContents(int i, int j) {
		if (nodeMap[i][j].contents == null) return;
		ST<Integer, Entity> contents = nodeMap[i][j].contents;
		
		for (Integer in : contents) {
			//tempEQ.enqueue(e);
			entityQ.enqueue(contents.get(in));
		}
		/*
		while (tempEQ != null) {
			entityQ.enqueue(tempEQ.dequeue());
		}
		*/
	}
	/*
	 * Checks the contents of a nodeMap and adds them to the queue of entities
	 */
	protected static void checkContents(Node[][] tempNodeMap) {
		if (tempNodeMap == null) return;
		entityQ = new Queue<Entity>();
		for (Node[] nArr : tempNodeMap) {
			for (Node n : nArr) {
				checkContents(n.col, n.row);
			}
		}
	}
	
}
