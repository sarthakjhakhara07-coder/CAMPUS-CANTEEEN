package canteen.service;

import canteen.app.*;
import canteen.model.*;
import canteen.util.*;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class OrderQueueService implements AutoCloseable {
    private final BlockingQueue<CanteenOrder> orderQueue = new LinkedBlockingQueue<>();
    private final ExecutorService kitchenWorker = Executors.newSingleThreadExecutor(r -> {
        Thread thread = new Thread(r, "canteen-kitchen-worker");
        thread.setDaemon(true);
        return thread;
    });

    public OrderQueueService() {
        kitchenWorker.submit(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    CanteenOrder order = orderQueue.take();
                    if (order.getStatus() != OrderStatus.PENDING) continue;

                    order.setStatus(OrderStatus.PREPARING);
                    System.out.println("[Kitchen Worker] Preparing token " + order.getToken().getNumber());

                    // Simulates kitchen preparation time for this console prototype.
                    Thread.sleep(4000);

                    if (order.getStatus() == OrderStatus.PREPARING) {
                        order.setStatus(OrderStatus.READY);
                            System.out.println("[Kitchen Worker] Token " + order.getToken().getNumber() + " is READY.");
                    }
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            }
        });
    }

    public void addOrder(CanteenOrder order) {
        orderQueue.offer(order);
        System.out.println("[Queue] Order added. Waiting orders: " + orderQueue.size());
    }

    public int getWaitingOrderCount() { return orderQueue.size(); }

    @Override
    public void close() {
        kitchenWorker.shutdownNow();
        try { kitchenWorker.awaitTermination(2, TimeUnit.SECONDS); }
        catch (InterruptedException ex) { Thread.currentThread().interrupt(); }
    }
}
