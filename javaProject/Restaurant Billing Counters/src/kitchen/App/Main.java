package kitchen.App;

import kitchen.Model.Counter;
import kitchen.Model.DaySales;
import kitchen.Model.DineInCounter;
import kitchen.Model.OnlineCounter;

public class Main {
    public static void main(String[] args) {

        DaySales sales = new DaySales();

        String[] dineItems = {
            "Pizza", "Soup", "Sushi", "Pasta"
        };

        String[] onlineItems = {
            "Soup", "Pasta", "Burger", "Pizza"
        };
        Counter[] counters = new Counter[2];

        counters[0] = new DineInCounter(dineItems, sales);
        counters[1] = new OnlineCounter(onlineItems, sales);

        Thread[] threads = new Thread[2];

        for(int i = 0; i < counters.length; i++) {

            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for(int i = 0; i < threads.length; i++) {
            try {
                threads[i].join();
            }
            catch(InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        int rejectedTotal = 0;

        System.out.println("---- Day summary ----");
            for(int i = 0; i < counters.length; i++) {

            System.out.println(
                counters[i].getName() + ": " +
                counters[i].getBills() + " bill(s), " +
                counters[i].getRejected() + " rejected, Rs. " +
                counters[i].getAmount()
            );

            rejectedTotal += counters[i].getRejected();
        }
        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + rejectedTotal);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
