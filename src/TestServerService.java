import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class TestServerService implements Runnable {

    public static final int CLIENT_PORT = 5656;

    private Socket s;
    private Scanner in;
    private Character1 character1;
    private GameServer server;

    
    public TestServerService(Socket aSocket, Character1 character1, GameServer server) {
        this.s = aSocket;
        this.character1 = character1;
        this.server = server;
        
    }

    
    @Override
    public void run() {
        try {
            in = new Scanner(s.getInputStream());
            processRequest();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                s.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    
    
    public void processRequest() throws IOException {
        while (true) {
        	
            if (!in.hasNext()) {
                return;
            }

            String command = in.next();

            if (command.equals("Quit")) {
                return;
            } else {
                executeCommand(command);
            }
            
        }
    }

    
    
    public void executeCommand(String command) throws IOException {
        if (command.equals("GETFROG")) {
            String msg = String.format("FROG %d %d %b %b %d",
                character1.getSpriteX(),
                character1.getSpriteY(),
                character1.getAlive(),
                character1.getOnLog(),
                GameProperties.SCORE);

            sendToClient(msg);
        } else if (command.equals("GETCARS")) {
            sendToClient(buildSpriteListMessage("CARS", server.getAllCars()));
            
        } else if (command.equals("GETLOGS")) {
            sendToClient(buildSpriteListMessage("LOGS", server.getAllLogs()));
            
        } else if (command.equals("STARTGAME")) {
        		GameProperties.gameWon = false;
            server.resetFrog();
            server.threadControl(true);
            
        } else if (command.equals("ENDGAME")) {
            server.threadControl(false);
            
        } else if (command.equals("HIDECARS")) {
            server.setObstaclesVisible(false);
            
        } else if (command.equals("SHOWCARS")) {
            server.setObstaclesVisible(true);
            
        } else if (command.equals("MOVEFROG")) {
            if (in.hasNext()) {
                String direction = in.next().toUpperCase();
                moveFrog(direction);
            }
        }
    }

    
    private synchronized void moveFrog(String direction) {
        if (!character1.getAlive() || GameProperties.gameWon) {
            return;
        }

        
        int x = character1.getSpriteX();
        int y = character1.getSpriteY();
        int step = GameProperties.CHARACTER_STEP;

        switch (direction) {
            case "UP":
                y -= step;
                break;
            case "DOWN":
                y += step;
                break;
            case "LEFT":
                x -= step;
                break;
            case "RIGHT":
                x += step;
                break;
            default:
                return;
        }

        
        // Keep frog within horizontal bounds and prevent moving below start row
        if (x < 0) {
            x = 0;
            
        } else if (x + character1.getSpriteWidth() > GameProperties.SCREEN_WIDTH) {
            x = GameProperties.SCREEN_WIDTH - character1.getSpriteWidth();
        }

        
        if (y > GameServer.FROG_START_Y) {
            y = GameServer.FROG_START_Y;
            
        } else if (y < 0) {
            y = 0;
        }

        
        character1.setSpriteX(x);
        character1.setSpriteY(y);

        int frogX = character1.getSpriteX();
        int frogY = character1.getSpriteY();
        
        
     
        // Win Conditions
        int goalY = 200;
        if (frogY <= goalY) {
            GameProperties.gameWon = true;
            GameProperties.SCORE += 100;
            character1.setOnLog(false);
            character1.setAlive(false);
            server.threadControl(false);
            return;
        }

        
        // Check if the frog is in the river/log area
        if (frogY >= 200 && frogY <= 440) {
            boolean onLog = false;

            for (Character2 log : server.getAllLogs()) {
                int lx = log.getSpriteX();
                int ly = log.getSpriteY();
                int lw = log.getSpriteWidth();
                int lh = log.getSpriteHeight();

                // Simple box check to see if frog is touching a log
                if (frogX + character1.getSpriteWidth() > lx && frogX < lx + lw &&
                    frogY + character1.getSpriteHeight() > ly && frogY < ly + lh) {
                    onLog = true;
                    break;
                }
            }

            if (onLog) {
                character1.setOnLog(true);
            } else {
            		character1.setOnLog(false);
                character1.setSpriteX(345);
                character1.setSpriteY(920);
                character1.setSpriteImage("frogger1.png");
                character1.setAlive(false);
                server.threadControl(false);
            }
            
        } else {
            character1.setOnLog(false);
        }
    }

    
    
    private String buildSpriteListMessage(String prefix, Character2[] items) {
        StringBuilder sb = new StringBuilder(prefix);
        for (Character2 item : items) {
            boolean vis = Boolean.TRUE.equals(item.getVisible());
            sb.append(" ")
              .append(item.getSpriteX()).append(" ")
              .append(item.getSpriteY()).append(" ")
              .append(vis);
        }
        return sb.toString();
    }

    
    
    private void sendToClient(String message) {
        String host = (s != null && s.getInetAddress() != null)
                ? s.getInetAddress().getHostAddress()
                : "localhost";

        try (Socket replySocket = new Socket(host, CLIENT_PORT);
             PrintWriter out = new PrintWriter(replySocket.getOutputStream(), true)) {
            out.println(message);
        } catch (IOException e) {
            System.err.println("Failed to send reply to " + host + ":" + CLIENT_PORT + " -> " + message);
        }
    }
}
