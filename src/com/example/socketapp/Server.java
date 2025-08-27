package com.example.socketapp;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        int port = 8080;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Сервер запущен на порту " + port);
            System.out.println("Ожидание подключения клиента...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Новое соединение от " +
                        clientSocket.getInetAddress().getHostAddress() +
                        " (порт: " + clientSocket.getPort() + ")");

                try (
                        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                        BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))
                ) {
                    out.println("Write your name.");
                    String name = in.readLine();
                    if (name == null || name.trim().isEmpty()) {
                        out.println("Error: empty name.");
                        System.out.println("Клиент не прислал имя.");
                        continue;
                    }
                    name = name.trim();
                    System.out.println("Имя получено: " + name);

                    out.println("Are you child? (yes/no)");
                    String answer = in.readLine();
                    if (answer == null) {
                        out.println("Error: no answer received.");
                        continue;
                    }
                    answer = answer.trim().toLowerCase();
                    System.out.println("Ответ клиента: " + answer);

                    if (answer.equals("yes")) {
                        out.println("Welcome to the kids area, " + name + "! Let's play!");
                        System.out.println("Отправлено: детская зона");
                    } else if (answer.equals("no")) {
                        out.println("Welcome to the adult zone, " + name + "! Have a good rest, or a good working day!");
                        System.out.println("Отправлено: взрослая зона");
                    } else {
                        out.println("I didn't understand. Defaulting to adult zone, " + name + "! Have a good day!");
                        System.out.println("Неизвестный ответ: " + answer);
                    }

                    out.println("Goodbye, " + name + "! Connection closing.");
                    System.out.println("Диалог завершён с " + name);

                } catch (IOException e) {
                    System.err.println("Ошибка при обработке клиента: " + e.getMessage());
                    e.printStackTrace();
                } finally {
                    clientSocket.close();
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка сервера: " + e.getMessage());
            e.printStackTrace();
        }
    }
}