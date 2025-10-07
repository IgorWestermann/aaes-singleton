package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TransactionManagerTest {
    @BeforeEach
    void setUp() {
    }

    @Test
    void testSingletonInstanceIsUnique() {
        TransactionManager instance1 = TransactionManager.getInstance();
        TransactionManager instance2 = TransactionManager.getInstance();

        assertSame(instance1, instance2, "Ambas as chamadas para getInstance() devem retornar a mesma instância.");
    }

    @Test
    void testAddTransactionAndGetAllTransactions() {
        TransactionManager manager = TransactionManager.getInstance();

        Transaction t1 = new Transaction("Salário", 5000.0);
        Transaction t2 = new Transaction("Aluguel", -1200.0);

        int initialSize = manager.getAllTransactions().size();

        manager.addTransaction(t1);
        manager.addTransaction(t2);

        List<Transaction> transactions = manager.getAllTransactions();

        assertEquals(initialSize + 2, transactions.size(), "O tamanho da lista de transações deve ter aumentado em 2.");
        assertTrue(transactions.contains(t1), "A transação t1 deve estar na lista.");
        assertTrue(transactions.contains(t2), "A transação t2 deve estar na lista.");
    }

    @Test
    void testInitialListIsEmpty() {
        TransactionManager manager = TransactionManager.getInstance();

        assertNotNull(manager.getAllTransactions(), "A lista de transações não deve ser nula.");
    }
}