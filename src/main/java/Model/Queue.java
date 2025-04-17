package Model;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Queue implements Runnable {
    private BlockingQueue<Client> clients;
    private AtomicInteger waitingPeriod;
    public volatile boolean running = true;



    public Queue() {
        this.clients = new LinkedBlockingQueue<>();
        this.waitingPeriod = new AtomicInteger(0);
    }


    public synchronized void addClientToQueue(Client newClient) {
        clients.add(newClient);
        waitingPeriod.addAndGet(newClient.getServiceTime());
    }


    public synchronized void processClients() {
        System.out.println("processing");
        Client client = clients.peek();
        if (client != null) {
            int newTime = client.getServiceTime() - 1;
            client.setServiceTime(newTime);
            if (client.getServiceTime() == 0) {
                clients.poll();
            }
        }
    }

    public synchronized int Statistics(){
        int totalTimeQueue = 0;
        for(Client client : clients){
            totalTimeQueue +=client.getServiceTime();
        }
        return totalTimeQueue;
    }

    public synchronized BlockingQueue<Client> getClients() {
        return clients;
    }

    public synchronized AtomicInteger getWaitingPeriod() {
        return waitingPeriod;
    }



    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
            processClients();
        }
    }

    public void stopQueue() {
        running = false;
    }
}
