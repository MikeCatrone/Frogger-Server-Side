import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;


//processing routine on server (B)
public class TestServerService implements Runnable {

	// communication back to the client
	final int CLIENT_PORT = 5656;

	private Socket s;
	private Scanner in;
	
	private Character1 character1;

	public TestServerService (Socket aSocket, Character1 character1) {
		this.s = aSocket;
		this.character1 = character1;
	}
	
	public void run() {
		
		try {
			in = new Scanner(s.getInputStream());
			processRequest( );
		} catch (IOException e){
			e.printStackTrace();
		} finally {
			try {
				s.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
	}
	//processing the requests
	public void processRequest () throws IOException {
		//if next request is empty then return
		while(true) {
			if(!in.hasNext( )){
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
	
	
	public void executeCommand(String command) throws IOException{
	
		
		if ( command.equals("GETFROG")) {
			

		} else if(command.equals("GETCARS")) {
			
			
		} else if(command.equals("GETLOGS")) {
			
			
		} else if(command.equals("STARTGAME")) {
			
			
		} else if(command.equals("MOVEFROG")) {
			
		}
		
	}
}
