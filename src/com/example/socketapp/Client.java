package com.example.socketapp;

import java.io.*;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        String host = "netology.homework";
        int port = 8080;

        try (
                Socket socket = new Socket(host, port);
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                BufferedReader console = new BufferedReader(new InputStreamReader(System.in))
        ) {
            String serverMessage = in.readLine();
            System.out.println("Сервер: " + serverMessage);

            System.out.print("Ваш ввод: ");
            String name = console.readLine();
            out.println(name);

            serverMessage = in.readLine();
            System.out.println("Сервер: " + serverMessage);

            System.out.print("Ваш ввод (yes/no): ");
            String answer = console.readLine();
            out.println(answer);

            serverMessage = in.readLine();
            System.out.println("Сервер: " + serverMessage);

            serverMessage = in.readLine();
            System.out.println("Сервер: " + serverMessage);

        } catch (IOException e) {
            System.err.println("Не удалось подключиться к серверу. Убедитесь, что:");
            System.err.println("   1. Сервер запущен");
            System.err.println("   2. В файле hosts есть строка: 127.0.0.1 netology.homework");
            System.err.println("   3. Порт 8080 свободен");
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}