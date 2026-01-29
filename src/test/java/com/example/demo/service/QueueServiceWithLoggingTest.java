package com.example.demo.service;

import com.example.demo.model.Client;
import com.example.demo.util.IdGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

class QueueServiceWithLoggingTest {

    private QueueService queueService;
    private static final Logger logger = Logger.getLogger(QueueServiceWithLoggingTest.class.getName());

    @BeforeEach
    void setUp() {
        queueService = new QueueService();

        // Настройка логгера для консоли
        ConsoleHandler handler = new ConsoleHandler();
        handler.setLevel(Level.ALL);
        logger.addHandler(handler);
        logger.setLevel(Level.ALL);
        logger.setUseParentHandlers(false); // чтобы не дублировались логи
    }

    @Test
    void testAddSingleClient() {
        Client c1 = new Client(IdGenerator.generateId(), "Али");
        queueService.addClient(c1);
        logger.info("Тест: добавление одного клиента");
        queueService.showQueue();
        assertEquals(1, queueService.getQueueSize());
    }

    @Test
    void testAddMultipleClients() {
        queueService.addClient(new Client(IdGenerator.generateId(), "Али"));
        queueService.addClient(new Client(IdGenerator.generateId(), "Максим"));
        queueService.addClient(new Client(IdGenerator.generateId(), "Данил"));
        logger.info("Тест: добавление нескольких клиентов");
        queueService.showQueue();
        assertEquals(3, queueService.getQueueSize());
    }

    @Test
    void testCallNextClient() {
        Client c1 = new Client(IdGenerator.generateId(), "Али");
        queueService.addClient(c1);
        Client next = queueService.callNextClient();
        logger.info("Тест: вызов следующего клиента");
        assertNotNull(next);
        assertEquals("Али", next.getName());
        queueService.showQueue();
        assertEquals(0, queueService.getQueueSize());
    }

    @Test
    void testCallNextClientEmptyQueue() {
        logger.info("Тест: вызов следующего из пустой очереди");
        Client next = queueService.callNextClient();
        assertNull(next);
    }

    @Test
    void testRemoveExistingClient() {
        Client c1 = new Client(IdGenerator.generateId(), "Максим");
        queueService.addClient(c1);
        logger.info("Тест: удаление существующего клиента");
        boolean removed = queueService.removeClientById(c1.getId());
        queueService.showQueue();
        assertTrue(removed);
        assertEquals(0, queueService.getQueueSize());
    }

    @Test
    void testRemoveNonExistingClient() {
        logger.info("Тест: удаление несуществующего клиента");
        boolean removed = queueService.removeClientById(999);
        assertFalse(removed);
    }

    @Test
    void testQueueSizeAfterOperations() {
        Client c1 = new Client(IdGenerator.generateId(), "Али");
        Client c2 = new Client(IdGenerator.generateId(), "Максим");
        queueService.addClient(c1);
        queueService.addClient(c2);
        queueService.callNextClient();
        logger.info("Тест: размер очереди после операций");
        queueService.showQueue();
        assertEquals(1, queueService.getQueueSize());
    }

    @Test
    void testOrderIsMaintained() {
        Client c1 = new Client(IdGenerator.generateId(), "Али");
        Client c2 = new Client(IdGenerator.generateId(), "Максим");
        queueService.addClient(c1);
        queueService.addClient(c2);
        logger.info("Тест: порядок очереди сохраняется");
        Client first = queueService.callNextClient();
        Client second = queueService.callNextClient();
        queueService.showQueue();
        assertEquals("Али", first.getName());
        assertEquals("Максим", second.getName());
    }

    @Test
    void testAddAfterCall() {
        Client c1 = new Client(IdGenerator.generateId(), "Али");
        queueService.addClient(c1);
        queueService.callNextClient();
        Client c2 = new Client(IdGenerator.generateId(), "Максим");
        queueService.addClient(c2);
        logger.info("Тест: добавление клиента после вызова предыдущего");
        queueService.showQueue();
        assertEquals(1, queueService.getQueueSize());
    }

    @Test
    void testRemoveFromEmptyQueue() {
        logger.info("Тест: удаление из пустой очереди");
        boolean removed = queueService.removeClientById(1);
        queueService.showQueue();
        assertFalse(removed);
    }
}
