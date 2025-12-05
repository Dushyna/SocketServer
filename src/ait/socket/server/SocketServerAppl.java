package ait.socket.server;

import ait.socket.server.task.ClientHandler;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import  java.util.concurrent.TimeUnit;

public class SocketServerAppl {
    public static void main(String[] args) throws InterruptedException {
        int port = 9000;
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        try (ServerSocket serverSocket = new ServerSocket(port);
            ) {
            while (true) {
                System.out.println("Server waiting on port " + port);
                Socket socket = serverSocket.accept();
                System.out.println("Client connected");
                System.out.println("Client Ip addres: " + socket.getInetAddress() + ":" + socket.getPort());
                executorService.execute(new ClientHandler(socket));

            }
            //executorService.shutdown();
           // executorService.awaitTermination(30, TimeUnit.SECONDS);
        } catch (IOException e) {
            e.printStackTrace();
        }finally {
            executorService.shutdown();
            executorService.awaitTermination(30, TimeUnit.SECONDS);
        }
    }
}
