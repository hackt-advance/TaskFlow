package com.example.tasktracker;

import com.example.tasktracker.controller.TaskController;
import com.example.tasktracker.repository.TaskRepository;
import com.example.tasktracker.service.TaskService;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TaskServer {
    private final HttpServer server;
    private final ExecutorService executor;

    public TaskServer(int port) throws IOException {
        TaskRepository repository = new TaskRepository();
        TaskService service = new TaskService(repository);
        TaskController controller = new TaskController(service);
        server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", controller::handleHome);
        server.createContext("/health", controller::handleHealth);
        server.createContext("/api/tasks", controller::handleTasks);
        executor = Executors.newFixedThreadPool(8);
        server.setExecutor(executor);
    }

    public void start() {
        server.start();
    }

    public void stop(int delaySeconds) {
        server.stop(delaySeconds);
        executor.shutdown();
    }
}
