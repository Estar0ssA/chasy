package com.example.demo.service;

import com.example.demo.model.Client;

import java.util.LinkedList;
import java.util.Queue;
import java.util.logging.Logger;

public class QueueService {

    private static final Logger logger = Logger.getLogger(QueueService.class.getName());

    private Queue<Client> queue = new LinkedList<>();

    // Добавить клиента
    public void addClient(Client client) {
        queue.offer(client);
        logger.info("Добавлен клиент: " + client);
    }

    // Вызвать следующего клиента
    public Client callNextClient() {
        if (queue.isEmpty()) {
            logger.warning("Попытка вызвать клиента, но очередь пуста");
            return null;
        }
        Client client = queue.poll();
        logger.info("Вызван следующий клиент: " + client);
        return client;
    }

    // Показать очередь
    public void showQueue() {
        if (queue.isEmpty()) {
            logger.info("Очередь пуста");
            return;
        }
        logger.info("Текущая очередь:");
        for (Client client : queue) {
            logger.info(client.toString());
        }
    }

    // Удалить клиента по ID
    public boolean removeClientById(int id) {
        boolean removed = queue.removeIf(client -> client.getId() == id);
        if (removed) {
            logger.info("Клиент с ID=" + id + " удалён");
        } else {
            logger.warning("Клиент с ID=" + id + " не найден");
        }
        return removed;
    }

    // Для тестов
    public int getQueueSize() {
        return queue.size();
    }
}
