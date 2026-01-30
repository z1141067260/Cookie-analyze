package com.analyze.cookie.controller;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class testx {

    public static void main(String[] args) {
        serverSocket();
    }

    static Integer i = 0;

    public static void serverSocket() {
        int port = 8888;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server is listening on port " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client connected");
                byte[] st = socket.getInputStream().readAllBytes();
                System.out.println(new String(st));
                if (i++ > 9999) {
                    socket.close();
                    break;
                }
            }
            System.out.println("File transfer completed");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
