package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        TransactionManager transactionManager = TransactionManager.getInstance();

        transactionManager.addTransaction(new Transaction("Compra de $90", -90.0));
        transactionManager.addTransaction(new Transaction("Depósito de $70", 70.0));
        transactionManager.addTransaction(new Transaction("Retirada de $50", -50.0));

        List<Transaction> transactions = transactionManager.getAllTransactions();
        for (Transaction transaction : transactions) {
            System.out.println("Descrição: " + transaction.getDescription());
            System.out.println("Valor: " + transaction.getAmount());
            System.out.println();
        }

    }
}