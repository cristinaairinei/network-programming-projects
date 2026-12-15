
import javax.swing.*;
import java.awt.*;
import java.io.*;

public class ChatGUI {
    public static void main(String[] args) throws Exception {
        Client client = new Client();

        String username = JOptionPane.showInputDialog("Enter your username:");
        client.sendMessage(username); //send the username to the server


        JFrame frame = new JFrame("TCP Mini Chat"); //create the main chat window
        frame.setSize(600, 700);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); //close the window when the user exits

        frame.addWindowListener(new java.awt.event.WindowAdapter() { //listen for window events and run when the window is closed
            public void windowClosed(java.awt.event.WindowEvent e) {
                try {
                    client.close();
                } catch (IOException ex) {
                    System.out.println("Error closing connection.");
                }
            }
        });


        JPanel chatPanel = new JPanel(); //create the panel for chat messages
        chatPanel.setLayout(new BoxLayout(chatPanel, BoxLayout.Y_AXIS));
        chatPanel.setBackground(new Color(255, 235, 240));

        JTextField messageField = new JTextField();
        JButton sendButton = new JButton("Send");

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(messageField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);
        frame.add(new JScrollPane(chatPanel), BorderLayout.CENTER); //add the chat panel with scrolling to the window
        frame.add(bottomPanel, BorderLayout.SOUTH); //add the bottom panel to the window

        sendButton.addActionListener(e -> { //send a message when the button is clicked
            String message = messageField.getText(); //get the text typed by the user
            if (!message.isEmpty()) {
                client.sendMessage(message); //send the message to the server
                addMessage(chatPanel, "Me: " + message, true); //display the sent message on the right
                messageField.setText("");
            }
        });

        messageField.addActionListener(e -> sendButton.doClick()); //allow sending messages by pressing enter

        Thread receiveThread = new Thread(() -> { //create a separate thread to receive messages from the server
            try {
                String message;
                while ((message = client.receiveMessage()) != null) {
                    String receivedMessage = message;
                    if (message.startsWith("[system] ")) { //check if the message is a system notification
                        receivedMessage = message.substring(9); //remove the system prefix
                    }
                    String finalMessage = receivedMessage;
                    SwingUtilities.invokeLater(() -> //update the interface on the swing event thread
                            addMessage(chatPanel, finalMessage, false)); //display received messages on the left
                }
            } catch (IOException e) {
                System.out.println("Disconnected from server.");
            }
        });
        receiveThread.start();
        frame.setVisible(true);
    }


    static void addMessage(JPanel chatPanel, String message, boolean mine) {
        JPanel row = new JPanel(new FlowLayout(mine ? FlowLayout.RIGHT : FlowLayout.LEFT) );
                //align sent messages right and received messages left

        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        row.setBackground(new Color(255, 235, 240));

        JLabel label = new JLabel(message); //create the message label
        label.setOpaque(true);

        label.setBackground(mine ? new Color(245, 150, 180) : Color.WHITE); //use pink for sent messages and white for received messages
        label.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        row.add(label);
        chatPanel.add(row);
        chatPanel.revalidate();
        chatPanel.repaint(); //redraw the interface
    }
}
//cd ~/PycharmProjects/TCP_minichat
//docker run --rm -it -p 127.0.0.1:5556:5556 -v "$PWD:/app" -w /app python:3.12-slim python -u server.py

//docker exec $(docker ps -q --filter publish=5556/tcp) uname -s