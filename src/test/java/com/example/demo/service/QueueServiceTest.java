package com.example.demo.service;

import com.example.demo.model.Client;
import com.example.demo.util.IdGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QueueServiceTest {

    private QueueService queueService;

    @BeforeEach
    void setUp() {
        queueService = new QueueService();
    }

    @Test
    void testAddSingleClient() {
        Client c1 = new Client(IdGenerator.generateId(), "Али");
        queueService.addClient(c1);
        assertEquals(1, queueService.getQueueSize());
    }

    @Test
    void testAddMultipleClients() {
        queueService.addClient(new Client(IdGenerator.generateId(), "Али"));
        queueService.addClient(new Client(IdGenerator.generateId(), "Максим"));
        queueService.addClient(new Client(IdGenerator.generateId(), "Данил"));
        assertEquals(3, queueService.getQueueSize());
    }

    @Test
    void testCallNextClient() {
        Client c1 = new Client(IdGenerator.generateId(), "Али");
        queueService.addClient(c1);
        Client next = queueService.callNextClient();
        assertNotNull(next);
        assertEquals("Али", next.getName());
        assertEquals(0, queueService.getQueueSize());
    }

    @Test
    void testCallNextClientEmptyQueue() {
        Client next = queueService.callNextClient();
        assertNull(next);
    }

    @Test
    void testRemoveExistingClient() {
        Client c1 = new Client(IdGenerator.generateId(), "Максим");
        queueService.addClient(c1);
        boolean removed = queueService.removeClientById(c1.getId());
        assertTrue(removed);
        assertEquals(0, queueService.getQueueSize());
    }

    @Test
    void testRemoveNonExistingClient() {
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
        assertEquals(1, queueService.getQueueSize());
    }

    @Test
    void testOrderIsMaintained() {
        Client c1 = new Client(IdGenerator.generateId(), "Али");
        Client c2 = new Client(IdGenerator.generateId(), "Максим");
        queueService.addClient(c1);
        queueService.addClient(c2);
        Client first = queueService.callNextClient();
        assertEquals("Али", first.getName());
        Client second = queueService.callNextClient();
        assertEquals("Максим", second.getName());
    }

    @Test
    void testAddAfterCall() {
        Client c1 = new Client(IdGenerator.generateId(), "Али");
        queueService.addClient(c1);
        queueService.callNextClient();
        Client c2 = new Client(IdGenerator.generateId(), "Максим");
        queueService.addClient(c2);
        assertEquals(1, queueService.getQueueSize());
    }

    @Test
    void testRemoveFromEmptyQueue() {
        boolean removed = queueService.removeClientById(1);
        assertFalse(removed);
    }
}
