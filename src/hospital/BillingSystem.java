package hospital;

import java.util.Stack;

public class BillingSystem {
    private Stack<Transaction> history;

    public BillingSystem() { history = new Stack<>(); }

    public void pay(int patientId, double amount) {
        Transaction t = new Transaction(patientId, amount);
        history.push(t);
        System.out.println("Paid: " + t);
    }

    public void undoLast() {
        if (history.isEmpty()) {
            System.out.println("No transactions to undo.");
        } else {
            Transaction t = history.pop();
            System.out.println("Undid transaction: " + t);
        }
    }

    private static class Transaction {
        int pid;
        double amount;
        long time;

        Transaction(int pid, double amount) {
            this.pid = pid; this.amount = amount; this.time = System.currentTimeMillis();
        }

        public String toString() {
            return String.format("Txn{pid=%d, amount=%.2f, time=%d}", pid, amount, time);
        }
    }
}
