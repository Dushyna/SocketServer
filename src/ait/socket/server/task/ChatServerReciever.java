package ait.socket.server.task;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.concurrent.BlockingQueue;

public class ChatServerReciever implements Runnable {
    private final BlockingQueue<String> messages;
    private final Socket socket;

    public ChatServerReciever(Socket socket, BlockingQueue<String> messages) {
        this.socket = socket;
        this.messages = messages;

    }

    @Override
    public void run() {
        try (socket) {
            BufferedReader socketReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            while (true) {
                String message = socketReader.readLine();
                if (message == null) {
                    System.out.println("Connection: " + socket.getInetAddress() + ":" + socket.getPort() + "closed by client");
                    break;
                }
                messages.put(message);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


    }
}
