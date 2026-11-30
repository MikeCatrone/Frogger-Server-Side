


import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;


import java.awt.Color;





public class GameServer {
	
	
	
	
	// Character variables
	
	private Character1 character1;  // The Frog
	

	
	// Array variables
	private Character2[] carRow1;
	private Character2[] carRow2;
	private Character2[] carRow3;
	
	
	private Character2[] logRow1;
	private Character2[] logRow2;
	private Character2[] logRow3;
	
	
	
	
	// Set up GUI
	public GameServer() {
		
		
		
		// Car Arrays //
		carRow1 = new Character2[4];
		carRow2 = new Character2[4];
		carRow3 = new Character2[4];
		
		
		
		carRow1[0] = new Character2();
		carRow1[1] = new Character2();
		carRow1[2] = new Character2();
		carRow1[3] = new Character2();

		carRow2[0] = new Character2();
		carRow2[1] = new Character2();
		carRow2[2] = new Character2();
		carRow2[3] = new Character2();
		
		carRow3[0] = new Character2();
		carRow3[1] = new Character2();
		carRow3[2] = new Character2();
		carRow3[3] = new Character2();
		
		
		
		// Log Arrays //
		logRow1 = new Character2[4];
		logRow2 = new Character2[4];
		logRow3 = new Character2[4];
		
		

		logRow1[0] = new Character2();
		logRow1[1] = new Character2();
		logRow1[2] = new Character2();
		logRow1[3] = new Character2();
		
		logRow2[0] = new Character2();
		logRow2[1] = new Character2();
		logRow2[2] = new Character2();
		logRow2[3] = new Character2();
		
		logRow3[0] = new Character2();
		logRow3[1] = new Character2();
		logRow3[2] = new Character2();
		logRow3[3] = new Character2();
		
		
		
		// Frogger
		character1 = new Character1();
		
		
	
		
		// Displaying the Characters //
		
		
		
		/////// Frogger //////////////
		
		
		character1.setSpriteX(345);
		character1.setSpriteY(920);
		character1.setSpriteWidth(50);
		character1.setSpriteHeight(50);
		character1.setSpriteImage("frogger1.png");
		
		
		
		

		
		////////////////////////////////////////////////////////////////////////////////////
		
		// Cars - Row 1
		
		carRow1[0].setSpriteX(15); carRow1[0].setSpriteY(840);
		carRow1[0].setSpriteWidth(50); carRow1[0].setSpriteHeight(50); 
		carRow1[0].setSpriteImage("car1.png"); carRow1[0].setMoving(false); carRow1[0].setVisible(true);
		carRow1[0].setCharacter1(character1); 
		
		
		
		
		//2nd car
		carRow1[1].setSpriteX(180); carRow1[1].setSpriteY(840);
		carRow1[1].setSpriteWidth(50); carRow1[1].setSpriteHeight(50); 
		carRow1[1].setSpriteImage("car1.png"); carRow1[1].setMoving(false); carRow1[1].setVisible(true);
		carRow1[1].setCharacter1(character1); 
		
		
		
		//3rd car
		carRow1[2].setSpriteX(360); carRow1[2].setSpriteY(840);
		carRow1[2].setSpriteWidth(50); carRow1[2].setSpriteHeight(50); 
		carRow1[2].setSpriteImage("car1.png"); carRow1[2].setMoving(false); carRow1[2].setVisible(true); 
		carRow1[2].setCharacter1(character1); 
		
		
		
		// 4th car
		carRow1[3].setSpriteX(620); carRow1[3].setSpriteY(840);
		carRow1[3].setSpriteWidth(50); carRow1[3].setSpriteHeight(50); 
		carRow1[3].setSpriteImage("car1.png"); carRow1[3].setMoving(false); carRow1[3].setVisible(true);
		carRow1[3].setCharacter1(character1); 
		
		
		
		
		////////////////////////////////////////////////
		// Cars - Row 2
		
		// 5th
		carRow2[0].setSpriteX(620); carRow2[0].setSpriteY(690);
		carRow2[0].setSpriteWidth(50); carRow2[0].setSpriteHeight(50); 
		carRow2[0].setSpriteImage("car1.png"); carRow2[0].setMoving(false); carRow2[0].setVisible(true);
		carRow2[0].setCharacter1(character1); 
		carRow2[0].setReverse(true);
		
		
		
		// 6th
		carRow2[1].setSpriteX(440); carRow2[1].setSpriteY(690);
		carRow2[1].setSpriteWidth(50); carRow2[1].setSpriteHeight(50); 
		carRow2[1].setSpriteImage("car1.png"); carRow2[1].setMoving(false); carRow2[1].setVisible(true);
		carRow2[1].setCharacter1(character1); 
		carRow2[1].setReverse(true);
		
		
		
		// 7th
		carRow2[2].setSpriteX(260); carRow2[2].setSpriteY(690);
		carRow2[2].setSpriteWidth(50); carRow2[2].setSpriteHeight(50); 
		carRow2[2].setSpriteImage("car1.png"); carRow2[2].setMoving(false); carRow2[2].setVisible(true);
		carRow2[2].setCharacter1(character1); 
		carRow2[2].setReverse(true);
		
				
		
		// 8th
		carRow2[3].setSpriteX(60); carRow2[3].setSpriteY(690);
		carRow2[3].setSpriteWidth(50); carRow2[3].setSpriteHeight(50); 
		carRow2[3].setSpriteImage("car1.png"); carRow2[3].setMoving(false); carRow2[3].setVisible(true);
		carRow2[3].setCharacter1(character1); 
		carRow2[3].setReverse(true);
		
				
				
		
		//////////////////////////////////////////////////////////////////////////////
		/// Cars - Row 3
		
		
		// 9th
		carRow3[0].setSpriteX(60); carRow3[0].setSpriteY(530);
		carRow3[0].setSpriteWidth(50); carRow3[0].setSpriteHeight(50); 
		carRow3[0].setSpriteImage("car1.png"); carRow3[0].setMoving(false); carRow3[0].setVisible(true);
		carRow3[0].setCharacter1(character1); 
		
		
		
		

		// 10th
		carRow3[1].setSpriteX(220); carRow3[1].setSpriteY(530);
		carRow3[1].setSpriteWidth(50); carRow3[1].setSpriteHeight(50); 
		carRow3[1].setSpriteImage("car1.png"); carRow3[1].setMoving(false); carRow3[1].setVisible(true);
		carRow3[1].setCharacter1(character1); 
		
		
		
		// 11th
		carRow3[2].setSpriteX(410); carRow3[2].setSpriteY(530);
		carRow3[2].setSpriteWidth(50); carRow3[2].setSpriteHeight(50); 
		carRow3[2].setSpriteImage("car1.png"); carRow3[2].setMoving(false); carRow3[2].setVisible(true);
		carRow3[2].setCharacter1(character1); 
		
		
		
		// 12th
		carRow3[3].setSpriteX(620); carRow3[3].setSpriteY(530);
		carRow3[3].setSpriteWidth(50); carRow3[3].setSpriteHeight(50); 
		carRow3[3].setSpriteImage("car1.png"); carRow3[3].setMoving(false); carRow3[3].setVisible(true);
		carRow3[3].setCharacter1(character1); 
		
		
		
	    
	    ///////////////////////////////////////////////////////////////////////////
	    
	    // Log Array 1
	    
	    
	    // Log 1
	    logRow1[0].setSpriteX(650); logRow1[0].setSpriteY(400);
	    logRow1[0].setSpriteWidth(150); logRow1[0].setSpriteHeight(50); 
	    logRow1[0].setSpriteImage("log1.png"); logRow1[0].setMoving(false); logRow1[0].setVisible(true); 
	    logRow1[0].setSleepTime(400);
	    logRow1[0].setCharacter1(character1); 
	    
	    
	    
	    // Log 2
	    logRow1[1].setSpriteX(420); logRow1[1].setSpriteY(400);
	    logRow1[1].setSpriteWidth(150); logRow1[1].setSpriteHeight(50); 
	    logRow1[1].setSpriteImage("log1.png"); logRow1[1].setMoving(false); logRow1[1].setVisible(true); 
	    logRow1[1].setSleepTime(400);
	    logRow1[1].setCharacter1(character1); 
	    
	    
	    
	    // Log 3
	    logRow1[2].setSpriteX(220); logRow1[2].setSpriteY(400);
	    logRow1[2].setSpriteWidth(150); logRow1[2].setSpriteHeight(50); 
	    logRow1[2].setSpriteImage("log1.png"); logRow1[2].setMoving(false); logRow1[2].setVisible(true); 
	    logRow1[2].setSleepTime(400);
	    logRow1[2].setCharacter1(character1); 
	    
	    
	    
	    // Log 4
	    logRow1[3].setSpriteX(20); logRow1[3].setSpriteY(400);
	    logRow1[3].setSpriteWidth(150); logRow1[3].setSpriteHeight(50); 
	    logRow1[3].setSpriteImage("log1.png"); logRow1[3].setMoving(false); logRow1[3].setVisible(true); 
	    logRow1[3].setSleepTime(400);
	    logRow1[3].setCharacter1(character1); 
	    
	    
	    
	    
	    //////////////////////////////////////////////////////////////////////////////////////////////
	    /// Log row 2
	    
	    // Log 5
	    logRow2[0].setSpriteX(620); logRow2[0].setSpriteY(325);
	    logRow2[0].setSpriteWidth(150); logRow2[0].setSpriteHeight(50); 
	    logRow2[0].setSpriteImage("log1.png"); logRow2[0].setMoving(false); logRow2[0].setVisible(true); 
	    logRow2[0].setSleepTime(300);
	    logRow2[0].setCharacter1(character1); 
	    
	    logRow2[0].setReverse(true);
	    
	    
	    // Log 6
	    logRow2[1].setSpriteX(420); logRow2[1].setSpriteY(325);
	    logRow2[1].setSpriteWidth(150); logRow2[1].setSpriteHeight(50); 
	    logRow2[1].setSpriteImage("log1.png"); logRow2[1].setMoving(false); logRow2[1].setVisible(true); 
	    logRow2[1].setSleepTime(300);
	    logRow2[1].setCharacter1(character1); 
	    
	    logRow2[1].setReverse(true);
	    
	    
	    
	    // Log 7
	    logRow2[2].setSpriteX(220); logRow2[2].setSpriteY(325);
	    logRow2[2].setSpriteWidth(150); logRow2[2].setSpriteHeight(50); 
	    logRow2[2].setSpriteImage("log1.png"); logRow2[2].setMoving(false); logRow2[2].setVisible(true); 
	    logRow2[2].setSleepTime(300);
	    logRow2[2].setCharacter1(character1); 
	   
	    logRow2[2].setReverse(true);
	    
	    
	    // Log 8
	    logRow2[3].setSpriteX(20); logRow2[3].setSpriteY(325);
	    logRow2[3].setSpriteWidth(150); logRow2[3].setSpriteHeight(50); 
	    logRow2[3].setSpriteImage("log1.png"); logRow2[3].setMoving(false); logRow2[3].setVisible(true); 
	    logRow2[3].setSleepTime(300);
	    logRow2[3].setCharacter1(character1); 
	   
	    logRow2[3].setReverse(true);
	    
	    
	    ///////////////////////////////////////////////////////////////
	    /// Log Row 3
	    
	    // log 9
	    logRow3[0].setSpriteX(620); logRow3[0].setSpriteY(250);
	    logRow3[0].setSpriteWidth(150); logRow3[0].setSpriteHeight(50); 
	    logRow3[0].setSpriteImage("log1.png"); logRow3[0].setMoving(false); logRow3[0].setVisible(true); 
	    logRow3[0].setSleepTime(400);
	    logRow3[0].setCharacter1(character1); 
	    
	    
	    
	    // log10
	    logRow3[1].setSpriteX(420); logRow3[1].setSpriteY(250);
	    logRow3[1].setSpriteWidth(150); logRow3[1].setSpriteHeight(50); 
	    logRow3[1].setSpriteImage("log1.png"); logRow3[1].setMoving(false); logRow3[1].setVisible(true); 
	    logRow3[1].setSleepTime(400);
	    logRow3[1].setCharacter1(character1); 
	    
	    
	    
	    // log11
	    logRow3[2].setSpriteX(220); logRow3[2].setSpriteY(250);
	    logRow3[2].setSpriteWidth(150); logRow3[2].setSpriteHeight(50); 
	    logRow3[2].setSpriteImage("log1.png"); logRow3[2].setMoving(false); logRow3[2].setVisible(true); 
	    logRow3[2].setSleepTime(400);
	    logRow3[2].setCharacter1(character1); 
	    
	    
	    
	    // log12
	    logRow3[3].setSpriteX(30); logRow3[3].setSpriteY(250);
	    logRow3[3].setSpriteWidth(150); logRow3[3].setSpriteHeight(50); 
	    logRow3[3].setSpriteImage("log1.png"); logRow3[3].setMoving(false); logRow3[3].setVisible(true); 
	    logRow3[3].setSleepTime(400);
	    logRow3[3].setCharacter1(character1); 
	    
	    
	    
	    // Listening Thread
	    final int SERVER_PORT = 5556;

		//game variables go here, pass to service

		//run server in own thread
		Thread t1 = new Thread ( new Runnable () {
			public void run ( ) {
				synchronized(this) {

					ServerSocket server;
					try {
						
						server = new ServerSocket(SERVER_PORT);
						System.out.println("Waiting for clients to connect...");
						
						while(true) {
							Socket s = server.accept();
							System.out.println("client connected");
							
							TestServerService myService = new TestServerService(s, character1);
							Thread t2 = new Thread(myService);
							t2.start();
						}
						
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
		
				}
			}
		});
		t1.start( );
	    
	    
	    
		
		
	}
	
	
		
	

	public static void main(String[] args) {
		
		// MAIN
		GameServer server = new GameServer();
	    server.threadControl(true);

	}

	
	
	
	// Thread call function //
	
	public void threadControl(boolean isOn) {
		if(isOn) {
			
			// Turn all cars on
			
			carRow1[0].startThread();
			carRow1[1].startThread();
			carRow1[2].startThread();
			carRow1[3].startThread();
			
			carRow2[0].startThread();
			carRow2[1].startThread();
			carRow2[2].startThread();
			carRow2[3].startThread();
			
			carRow3[0].startThread();
			carRow3[1].startThread();
			carRow3[2].startThread();
			carRow3[3].startThread();
			
			
			
			logRow1[0].startThread();
			logRow1[1].startThread();
			logRow1[2].startThread();
			logRow1[3].startThread();
			
			logRow2[0].startThread();
			logRow2[1].startThread();
			logRow2[2].startThread();
			logRow2[3].startThread();
			
			logRow3[0].startThread();
			logRow3[1].startThread();
			logRow3[2].startThread();
			logRow3[3].startThread();
			
			
			
		} else if(isOn == false) {
			
			// Turn all cars and logs off
			
			carRow1[0].stopThread();
			carRow1[1].stopThread();
			carRow1[2].stopThread();
			carRow1[3].stopThread();
			
			carRow2[0].stopThread();
			carRow2[1].stopThread();
			carRow2[2].stopThread();
			carRow2[3].stopThread();
			
			carRow3[0].stopThread();
			carRow3[1].stopThread();
			carRow3[2].stopThread();
			carRow3[3].stopThread();
			
			
			
			logRow1[0].stopThread();
			logRow1[1].stopThread();
			logRow1[2].stopThread();
			logRow1[3].stopThread();
			
			logRow2[0].stopThread();
			logRow2[1].stopThread();
			logRow2[2].stopThread();
			logRow2[3].stopThread();
			
			logRow3[0].stopThread();
			logRow3[1].stopThread();
			logRow3[2].stopThread();
			logRow3[3].stopThread();
			
			
		}
		
	}
	
	
	
		

}

