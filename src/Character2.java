import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class Character2 extends Sprite{
	
	
	// 2 new attributes
	
	private Boolean moving;
	private Boolean visible;
	
	private Thread t;
	
	
	
	// for adjusting different speeds 
	private int sleepTime = 200; // default delay
	
	
	
	// for direction
	private boolean reverse = false;
	

	
	// Link to the JLabel from GamePrep
	private JLabel character2Label;
	private JButton startButton;
	
	
	
	// Link to character1 for collision logic below
	private Character1 character1;
	
	
	// Link to character 1 label
	private JLabel character1Label;
	
	

	
	
	// Getters and Setters for moving and visibility 
	
	
	// speeds
	public int getSleepTime() {
	    return sleepTime;
	}
	
	

	public void setSleepTime(int sleepTime) {
	    this.sleepTime = sleepTime;
	}
	
	


	// movement direction
	public boolean getReverse() {
		return reverse;
	}



	public void setReverse(boolean reverse) {
		this.reverse = reverse;
	}


	

	

	// movement
	public Boolean getMoving() {
		return moving;
	}


	public void setMoving(Boolean moving) {
		this.moving = moving;
	}




	// visibility
	public Boolean getVisible() {
		return visible;
	}


	public void setVisible(Boolean visible) {
		this.visible = visible;
	}
	
	
	
	
	// Display function
	public void display() {
		super.display();
		System.out.println("moving: " + moving);
		System.out.println("visible: " + visible);
		
	}
	
	
	
	// Show and hide methods for car 1
	
	public void hide() {
		this.visible = false;
	}
	
	
	public void show() {
		this.visible = true;
		
	}
	
	
	
	
	// Get and set character 2 label
	public JLabel getCharacter2Label() {
		return character2Label;
	}


	public void setCharacter2Label(JLabel character2Label) {
		this.character2Label = character2Label;
	}


	
	
	
	// For start button
	public JButton getStartButton() {
		return startButton;
	}


	public void setStartButton(JButton startButton) {
		this.startButton = startButton;
	}
	
	
	
	
	
	// For character 1
	public Character1 getCharacter1() {
		return character1;
	}


	public void setCharacter1(Character1 character1) {
		this.character1 = character1;
	}
	
	
	
	// JLabel for character 1. Needed for collisions 
	public JLabel getCharacter1label() {
		return character1Label;
	}


	public void setCharacter1label(JLabel character1Label) {
		this.character1Label = character1Label;
	}
	


	
	
	// Constructor

	public Character2() {
		super(0, 0, 124, 200, "car1.png");
		this.moving = false;
		this.visible = true;
		
		
//		this.character2Label = new JLabel();
		this.character2Label = null;
		
		this.startButton = null;
		
	}




}
