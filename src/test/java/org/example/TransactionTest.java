package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {
    @Test
    void testTransactionCreationAndGetters() {
        String description = "Transferência para Conta Corrente";
        double amount = 350.75;

        Transaction transaction = new Transaction(description, amount);

        assertEquals(description, transaction.getDescription(), "A descrição da transação deve corresponder ao valor fornecido.");
        assertEquals(amount, transaction.getAmount(), 0.001, "O valor da transação deve corresponder ao valor fornecido.");
    }
}