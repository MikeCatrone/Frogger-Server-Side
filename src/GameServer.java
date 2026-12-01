
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class GameServer {

    public static final int SERVER_PORT = 5556;
    public static final int FROG_START_X = 345;
    public static final int FROG_START_Y = 920;

    private Character1 character1; // The Frog

    private Character2[] carRow1;
    private Character2[] carRow2;
    private Character2[] carRow3;

    private Character2[] logRow1;
    private Character2[] logRow2;
    private Character2[] logRow3;

    
    public GameServer() {
    	
        carRow1 = new Character2[4];
        carRow2 = new Character2[4];
        carRow3 = new Character2[4];

        for (int i = 0; i < 4; i++) {
            carRow1[i] = new Character2();
            carRow2[i] = new Character2();
            carRow3[i] = new Character2();
        }

        
        logRow1 = new Character2[4];
        logRow2 = new Character2[4];
        logRow3 = new Character2[4];

        for (int i = 0; i < 4; i++) {
            logRow1[i] = new Character2();
            logRow2[i] = new Character2();
            logRow3[i] = new Character2();
        }

        
        character1 = new Character1();
        resetFrog();

        
        // Cars - Row 1
        carRow1[0].setSpriteX(15);  carRow1[0].setSpriteY(840);
        carRow1[1].setSpriteX(180); carRow1[1].setSpriteY(840);
        carRow1[2].setSpriteX(360); carRow1[2].setSpriteY(840);
        carRow1[3].setSpriteX(620); carRow1[3].setSpriteY(840);
        
        for (int i = 0; i < 4; i++) {
            carRow1[i].setSpriteWidth(50);
            carRow1[i].setSpriteHeight(50);
            carRow1[i].setSpriteImage("car1.png");
            carRow1[i].setMoving(false);
            carRow1[i].setVisible(true);
            carRow1[i].setCharacter1(character1);
        }

        
        // Cars - Row 2 (reverse)
        carRow2[0].setSpriteX(620); carRow2[0].setSpriteY(690);
        carRow2[1].setSpriteX(440); carRow2[1].setSpriteY(690);
        carRow2[2].setSpriteX(260); carRow2[2].setSpriteY(690);
        carRow2[3].setSpriteX(60);  carRow2[3].setSpriteY(690);
        
        for (int i = 0; i < 4; i++) {
            carRow2[i].setSpriteWidth(50);
            carRow2[i].setSpriteHeight(50);
            carRow2[i].setSpriteImage("car2.png");
            carRow2[i].setMoving(false);
            carRow2[i].setVisible(true);
            carRow2[i].setCharacter1(character1);
            carRow2[i].setReverse(true);
        }

        
        // Cars - Row 3
        carRow3[0].setSpriteX(60);  carRow3[0].setSpriteY(530);
        carRow3[1].setSpriteX(220); carRow3[1].setSpriteY(530);
        carRow3[2].setSpriteX(410); carRow3[2].setSpriteY(530);
        carRow3[3].setSpriteX(620); carRow3[3].setSpriteY(530);
        
        for (int i = 0; i < 4; i++) {
            carRow3[i].setSpriteWidth(50);
            carRow3[i].setSpriteHeight(50);
            carRow3[i].setSpriteImage("car1.png");
            carRow3[i].setMoving(false);
            carRow3[i].setVisible(true);
            carRow3[i].setCharacter1(character1);
        }

        
  
        // Logs - Row 1
        logRow1[0].setSpriteX(650); logRow1[0].setSpriteY(400);
        logRow1[1].setSpriteX(420); logRow1[1].setSpriteY(400);
        logRow1[2].setSpriteX(220); logRow1[2].setSpriteY(400);
        logRow1[3].setSpriteX(20);  logRow1[3].setSpriteY(400);
        
        for (int i = 0; i < 4; i++) {
            logRow1[i].setSpriteWidth(150);
            logRow1[i].setSpriteHeight(50);
            logRow1[i].setSpriteImage("log1.png");
            logRow1[i].setMoving(false);
            logRow1[i].setVisible(true);
            logRow1[i].setSleepTime(400);
            logRow1[i].setCharacter1(character1);
        }

        
        // Logs - Row 2 (reverse)
        logRow2[0].setSpriteX(620); logRow2[0].setSpriteY(325);
        logRow2[1].setSpriteX(420); logRow2[1].setSpriteY(325);
        logRow2[2].setSpriteX(220); logRow2[2].setSpriteY(325);
        logRow2[3].setSpriteX(20);  logRow2[3].setSpriteY(325);
        
        for (int i = 0; i < 4; i++) {
            logRow2[i].setSpriteWidth(150);
            logRow2[i].setSpriteHeight(50);
            logRow2[i].setSpriteImage("log1.png");
            logRow2[i].setMoving(false);
            logRow2[i].setVisible(true);
            logRow2[i].setSleepTime(300);
            logRow2[i].setCharacter1(character1);
            logRow2[i].setReverse(true);
        }

        
        // Logs - Row 3
        logRow3[0].setSpriteX(620); logRow3[0].setSpriteY(250);
        logRow3[1].setSpriteX(420); logRow3[1].setSpriteY(250);
        logRow3[2].setSpriteX(220); logRow3[2].setSpriteY(250);
        logRow3[3].setSpriteX(30);  logRow3[3].setSpriteY(250);
        
        for (int i = 0; i < 4; i++) {
        	
            logRow3[i].setSpriteWidth(150);
            logRow3[i].setSpriteHeight(50);
            logRow3[i].setSpriteImage("log1.png");
            logRow3[i].setMoving(false);
            logRow3[i].setVisible(true);
            logRow3[i].setSleepTime(400);
            logRow3[i].setCharacter1(character1);
        }

        
        
        // Listening thread for client commands on port 5556
        Thread listenerThread = new Thread(new Runnable() {
        	
            @Override
            public void run() {
            	
                try (ServerSocket serverSocket = new ServerSocket(SERVER_PORT)) {
                    System.out.println("GameServer listening on port " + SERVER_PORT + "...");
                    
                    while (true) {
                        Socket clientSocket = serverSocket.accept();
                        System.out.println("Client connected from " + clientSocket.getInetAddress());
                        TestServerService service = new TestServerService(clientSocket, character1, GameServer.this);
                        new Thread(service).start();
                    }
                    
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
        listenerThread.start();
    }

    
    
    public synchronized void resetFrog() {
        character1.setSpriteX(FROG_START_X);
        character1.setSpriteY(FROG_START_Y);
        character1.setSpriteWidth(50);
        character1.setSpriteHeight(50);
        character1.setSpriteImage("frogger1.png");
        character1.setOnLog(false);
    }

    
    public synchronized void setObstaclesVisible(boolean visible) {
        for (int i = 0; i < 4; i++) {
            carRow1[i].setVisible(visible);
            carRow2[i].setVisible(visible);
            carRow3[i].setVisible(visible);
            logRow1[i].setVisible(visible);
            logRow2[i].setVisible(visible);
            logRow3[i].setVisible(visible);
        }
    }

    
    public Character1 getCharacter1() {
        return character1;
    }

    
    public Character2[] getAllCars() {
        return new Character2[] {
            carRow1[0], carRow1[1], carRow1[2], carRow1[3],
            carRow2[0], carRow2[1], carRow2[2], carRow2[3],
            carRow3[0], carRow3[1], carRow3[2], carRow3[3]
        };
    }

    
    public Character2[] getAllLogs() {
        return new Character2[] {
            logRow1[0], logRow1[1], logRow1[2], logRow1[3],
            logRow2[0], logRow2[1], logRow2[2], logRow2[3],
            logRow3[0], logRow3[1], logRow3[2], logRow3[3]
        };
    }

    
    
    public static void main(String[] args) {
        new GameServer();
    }

    
    
    public void threadControl(boolean isOn) {
        Character2[] allCars = getAllCars();
        Character2[] allLogs = getAllLogs();

        if (isOn) {
        	
            character1.setAlive(true);
            
            for (Character2 car : allCars) {
                car.startThread();
            }
            
            for (Character2 log : allLogs) {
                log.startThread();
            }
        } else {
            character1.setAlive(false);
            
            for (Character2 car : allCars) {
                car.stopThread();
            }
            
            for (Character2 log : allLogs) {
                log.stopThread();
            }
        }
    }
}
