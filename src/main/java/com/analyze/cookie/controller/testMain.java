package com.analyze.cookie.controller;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class testMain {

    public static void main(String[] args) {
        int port = 8888;
        File file = new File("C:\\temp\\devecostudio-windows-6.0.1.260.zip");
        long fileSize = file.length();

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server is listening on port " + port);
            Socket socket = serverSocket.accept();
            System.out.println("Client connected");

            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

            // 获取客户端请求的起始位置
            long start = dis.readLong();
            System.out.println("Start from: " + start);

            FileInputStream fis = new FileInputStream(file);
            fis.skip(start); // 跳过已传输的部分

            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                dos.write(buffer, 0, bytesRead);
                dos.flush();
            }

            fis.close();
            socket.close();
            System.out.println("File transfer completed");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void dfg(String[] args) {
        String host = "10.249.25.177";
        int port = 8888;
        File file = new File("C:\\temp\\devecostudio-windows-6.0.1.260.zip");

        try (Socket socket = new Socket(host, port)) {
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

            // 获取已下载的文件大小
            long start = file.exists() ? file.length() : 0;
            dos.writeLong(start);

            FileOutputStream fos = new FileOutputStream(file, true);
            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = dis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }

            fos.close();
            socket.close();
            System.out.println("File download completed");
        } catch (IOException e) {
            System.err.println("Connection lost. Retrying...");
            // 可以在这里添加重试逻辑
        }
    }


    public static void ccc() {

        String cmd = "arp -a";
        try {
            Process process = Runtime.getRuntime().exec(cmd);
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream(), "GB18030"));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();
            process.waitFor();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

    }
}
