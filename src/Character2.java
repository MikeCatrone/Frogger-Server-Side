
public class Character2 extends Sprite implements Runnable {
	
	
	// 2 new attributes
	
	private Boolean moving;
	private Boolean visible;
	
	private Thread t;
	
	
	
	// for adjusting different speeds 
	private int sleepTime = 200; // default delay
	
	
	
	// for direction
	private boolean reverse = false;
	

	
	
	
	// Link to character1 for collision logic below
	private Character1 character1;
	
	


	
	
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
	
	
	
	
	
	// For character 1
	public Character1 getCharacter1() {
		return character1;
	}


	public void setCharacter1(Character1 character1) {
		this.character1 = character1;
	}
	
	
	
	
	

	
	// Constructor

	public Character2() {
		super(0, 0, 124, 200, "car1.png");
		this.moving = false;
		this.visible = true;
		
		
	}


	
	


	public void startThread() {
		
		if(!this.moving) {
			
			this.moving = true;
			t = new Thread(this, "Character2Movement");
			t.start();
			
			
		}
		
	}
	
	
	
	public void stopThread() {
		this.moving = false;
		
	}
	
	
	
	
	
	// For Threads
	
	@Override
	public void run() {
		
		//character 2 moving on the screen
		this.moving = true;
		
		
		this.character1.setSpriteImage("frogger1.png");
		
		
		// start moving x coordinate. Keep moving until something sets moving to false
		while(this.moving && character1.getAlive() == true) {
			
			// movement routine //
			
			
			// Get coordinates
			int x = this.spriteX;
			int y = this.spriteY;
			
			
			
			
			// For direction
			if(this.getReverse() == true) {
				x -= GameProperties.CHARACTER_STEP;
				
			} else {
				x += GameProperties.CHARACTER_STEP;
				
			}
			
			
			// For direction
			if (x > GameProperties.SCREEN_WIDTH) {
				x = -1 * this.spriteWidth;
				
			}else if (x + this.spriteWidth < 0) {
			    x = GameProperties.SCREEN_WIDTH; // Wraps from left to right
			}
			
			
			// Update character2's x and y
			this.setSpriteX(x);
			this.setSpriteY(y);
			
			
			
			
			// Detect collision with character1. Need to define attribute above (no NEW)
			this.detectCollision();
			
			
			
			// Pause operations for 500ms
			
			try {
				Thread.sleep(this.sleepTime);
				
			} catch (InterruptedException e) {
				
				//prints error in console
				e.printStackTrace();
				
			} catch (Exception e) {
				
				e.printStackTrace();
				
				
			} finally {
				
				
			}
			
			
			
		}
		
		
	
	}
	
	
	
	private void detectCollision() {
		
		if (this.r.intersects(this.character1.getRectangle() )) {
			
			
			// If interacting with the log, Frogger will be safe
			
			if(this.getSpriteImage().contains("log")) {
				
				
				int frogX;
				
				
				// Takes into account for reverse movement
				if (this.getReverse()) {
	                frogX = this.character1.getSpriteX() - GameProperties.CHARACTER_STEP;
	                
	            } else {
	                frogX = this.character1.getSpriteX() + GameProperties.CHARACTER_STEP;
	            }
				
				
	            
	            // Update the frog's state and on-screen label location
	            this.character1.setSpriteX(frogX);
	            
	            
	            this.character1.setOnLog(true);
	            
				
			} else {
				
				// Hit by a car
				
				
				// If hit, subtract global score by 50 points.
				GameProperties.SCORE -= 50;
				System.out.println(GameProperties.SCORE);
				
				
				this.character1.setOnLog(false);
				
				// Change graphic when hit
				this.setSpriteImage("car1.png");
				
				
				
				this.character1.setAlive(false);
				
				this.stopThread();
				
				
				
							
				
				// Change graphic of frogger when hit (Optional)
				this.character1.setSpriteImage("frogger1.png");
				
				
				
				// Moves from to the beginning after being hit
				this.character1.setSpriteX(345);
				this.character1.setSpriteY(920);
				
				
				
			}
			
			
	
			
		}
	}

}
