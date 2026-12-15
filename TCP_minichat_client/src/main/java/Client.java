
import java.net.*;
import java.io.*;

public class Client {
    Socket socket;
    PrintWriter out; //send
    BufferedReader in; //receive

    //constructor that connects to the tcp server when we create a new object
    public Client() throws Exception {
        socket = new Socket("127.0.0.1", 5556); //connect to the server ip and port
        out = new PrintWriter(socket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        //getOutputStream flux sends data, getInputStream receives data
    }

    //methods
    public void sendMessage(String message) {
        out.println(message); //send the message and add a newline for readline (1 complete line)
        //println also flushes automatically because autoflush is true
    }

    public String receiveMessage() throws IOException {
        return in.readLine();
    }

    public void close() throws IOException {
        socket.close();
    }
}
