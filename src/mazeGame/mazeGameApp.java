package mazeGame;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JCheckBox;
import java.awt.FlowLayout;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * This is the main app/GUI of the game
 * @author Morgan Fidler
 */
public class mazeGameApp extends JFrame {
	
	protected static int windowWidth = 960;
	protected static int windowHeight = 540;

	protected static final long serialVersionUID = 1L;
	protected JPanel mazeGame;
	protected static JPanel mazePanel;
	
	protected static int cols = 15;
	protected static int rows = 15;
	
	protected int recordTime = 0; // update only if current time is LESS THAN record OR if record = 0.
	protected int currentTime = 0; // use nanotime and update every second
	
	protected static Maze maze;
	protected static Player player = new Player(100, 100, 5);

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
		
		JPanel settingsPanel = new JPanel();
		mazeGame.add(settingsPanel, BorderLayout.WEST);
		settingsPanel.setLayout(new GridLayout(4, 4, 0, 0));
		
		JPanel timerPanel = new JPanel();
		FlowLayout fl_timerPanel = (FlowLayout) timerPanel.getLayout();
		fl_timerPanel.setAlignment(FlowLayout.LEFT);
		settingsPanel.add(timerPanel);
		
		JPanel algsPanel = new JPanel();
		FlowLayout fl_algsPanel = (FlowLayout) algsPanel.getLayout();
		fl_algsPanel.setAlignment(FlowLayout.LEFT);
		settingsPanel.add(algsPanel);
		
		JCheckBox alg1ChkBox = new JCheckBox("New check box");
		alg1ChkBox.setVerticalAlignment(SwingConstants.TOP);
		alg1ChkBox.setFont(new Font("Tahoma", Font.PLAIN, 12));
		algsPanel.add(alg1ChkBox);
		
		JCheckBox alg2ChkBox = new JCheckBox("New check box");
		alg2ChkBox.setVerticalAlignment(SwingConstants.TOP);
		alg2ChkBox.setFont(new Font("Tahoma", Font.PLAIN, 12));
		algsPanel.add(alg2ChkBox);
		
		JPanel controlPanel = new JPanel();
		FlowLayout fl_controlPanel = (FlowLayout) controlPanel.getLayout();
		fl_controlPanel.setAlignment(FlowLayout.LEFT);
		settingsPanel.add(controlPanel);
		
		JPanel initPanel = new JPanel();
		FlowLayout fl_initPanel = (FlowLayout) initPanel.getLayout();
		fl_initPanel.setAlignment(FlowLayout.LEFT);
		settingsPanel.add(initPanel);
		
		mazePanel = new JPanel();
		mazePanel.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				int key = e.getKeyCode();

			    // Up (W or Up Arrow)
			    if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) {
			        
			    }
			    // Down (S or Down Arrow)
			    if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) {
			        
			    }
			    // Left (A or Left Arrow)
			    if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
			        
			    }
			    // Right (D or Right Arrow)
			    if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
			    }
			}
		});
		mazePanel.setLayout(new BorderLayout());
		mazeGame.add(mazePanel, BorderLayout.CENTER);
	}

	/*
	 * Initializes a maze game
	 */
	private void initMaze() {
	    Node[][] nodeMap = new Node[cols][rows];
	    for (int i = 0; i < cols; i++) {
	    	for (int j = 0; j < rows; i++) {
	    		nodeMap[i][j] = new Node(null, null, i, j);
	    	}
	    }
	    maze = new Maze(cols, rows, nodeMap);

	    mazePanel.add(StdDrawEmbedded.getDrawPanel(), BorderLayout.CENTER);
	    mazePanel.revalidate();
	    mazePanel.repaint();
	    StdDrawEmbedded.enableDoubleBuffering();

	    maze.draw();
	    mazeGameControl.spellScrollSolve(maze); // Remove before shipping, use only to use the scroll
	}

	
}
