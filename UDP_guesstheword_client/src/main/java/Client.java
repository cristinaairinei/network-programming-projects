import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket(); //we create the udp socket
        //the client receives autom. a local port
        Scanner sc = new Scanner(System.in); //we create a scanner obj that will read from the keyboard

        InetAddress ip = InetAddress.getByName("127.0.0.1");// ip adress of the server

        for (int i = 1; i <= 5; i++) {

            System.out.print("Enter a word: ");
            String word = sc.nextLine();//reads the user's input
            byte[] data = word.getBytes();//convert into bytes the word

            DatagramPacket packet = new DatagramPacket(data, data.length, ip, 5555);//packet for sending
            socket.send(packet);

            byte[] buffer = new byte[1024];//temporary buffer to store the server's response
            DatagramPacket response = new DatagramPacket(buffer, buffer.length); //we create a packet for receiving
            socket.receive(response);
            String result = new String(response.getData(), 0, response.getLength());//convert into string

            System.out.println("Server: " + result);
            if (result.equals("Correct!") || result.startsWith("Game over!")) {
                break;
            }

            System.out.println("Attempts remaining: " + (5 - i));
        }

        socket.close();
        sc.close();
    }
}

//cd ~/PycharmProjects/UDP_guesstheword
//docker run --rm -it -p 127.0.0.1:5555:5555/udp -v "$PWD:/app" -w /app python:3.12-slim python -u server.py

//docker exec $(docker ps -q --filter publish=5555/udp) uname -s