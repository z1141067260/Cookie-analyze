package com.analyze.cookie.controller;

import java.io.IOException;
import java.net.Socket;

public class testClient {
    public static void main(String[] args) {
        client();
    }

    public static void client() {
        String host = "10.249.25.177";
        int port = 8888;

        try (Socket socket = new Socket(host, port)) {
            socket.getOutputStream().write("Hello, server!".getBytes());



            socket.close();
        } catch (IOException e) {
            System.err.println("Connection lost. Retrying...");
            // 可以在这里添加重试逻辑
        }
    }
}
