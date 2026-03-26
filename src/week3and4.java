import java.util.*;

class Transaction {
    String id;
    double fee;
    String timestamp;  // format HH:MM

    public Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

public class TransactionSorter {

    // Bubble Sort: sort by fee (small batches ≤100)
    public static void bubbleSortFees(List<Transaction> transactions) {
        int n = transactions.size();
        boolean swapped;
        int totalSwaps = 0;
        int totalPasses = 0;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            totalPasses++;
            for (int j = 0; j < n - i - 1; j++) {
                if (transactions.get(j).fee > transactions.get(j + 1).fee) {
                    Collections.swap(transactions, j, j + 1);
                    swapped = true;
                    totalSwaps++;
                }
            }
            if (!swapped) break; // early termination
        }

        System.out.println("BubbleSort (fees): " + transactions + " // " + totalPasses + " passes, " + totalSwaps + " swaps");
    }

    // Insertion Sort: sort by fee + timestamp (medium batches 100–1,000)
    public static void insertionSortFeeTimestamp(List<Transaction> transactions) {
        int n = transactions.size();
        for (int i = 1; i < n; i++) {
            Transaction key = transactions.get(i);
            int j = i - 1;

            while (j >= 0 && (transactions.get(j).fee > key.fee ||
                    (transactions.get(j).fee == key.fee &&
                            transactions.get(j).timestamp.compareTo(key.timestamp) > 0))) {
                transactions.set(j + 1, transactions.get(j)); // shift right
                j--;
            }
            transactions.set(j + 1, key); // insert key
        }

        System.out.println("InsertionSort (fee+ts): " + transactions);
    }

    // Flag high-fee outliers
    public static void flagHighFeeOutliers(List<Transaction> transactions, double threshold) {
        List<Transaction> outliers = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.fee > threshold) outliers.add(t);
        }
        System.out.println("High-fee outliers: " + outliers);
    }

    public static void main(String[] args) {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));

        // Small batch → use Bubble Sort
        bubbleSortFees(new ArrayList<>(transactions));

        // Medium batch → use Insertion Sort
        insertionSortFeeTimestamp(new ArrayList<>(transactions));

        // Flag high-fee outliers (> $50)
        flagHighFeeOutliers(transactions, 50.0);
    }
}