package BusinessLogic;

import GUI.DataView;
import Model.Client;
import Model.Queue;
import java.util.ArrayList;

public class Scheduler {

    private ArrayList<Queue> queues;
    private int maxNoServers;
    private Strategy strategy;
    DataView view;

    public Scheduler(int maxNoServers) {
        this.maxNoServers = maxNoServers;
        this.view = new DataView();
        if(view.getStrategy().equals("Time")){
            this.strategy = new ConcreteStrategyTime();
        }
        else if(view.getStrategy().equals("ShortestQueue")){
            this.strategy = new shortestQueueSstrategy();
        }
        this.queues = new ArrayList<>();

        for (int i = 0; i < maxNoServers; i++) {
            Queue queue = new Queue();
            queues.add(queue);
            Thread t = new Thread(queue);
            t.start();
        }

    }


    public synchronized void dispatchClient(Client client) {
        strategy.addClient(queues, client);
    }


    public synchronized String printQueues() {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Queue queue : queues) {
            sb.append("Queue ").append(i).append(":\n");
            if (queue.getClients().isEmpty()) {
                sb.append("Empty\n");
            } else {
                for (Client client : queue.getClients()) {
                    sb.append("Client id: ").append(client.getId())
                            .append(" - Arrival Time: ").append(client.getArrivalTime())
                            .append(" Service Time: ").append(client.getServiceTime()).append("\n");
                }
            }
            sb.append("\n");
            i++;
        }
        return sb.toString();
    }
    public synchronized void averageWaitingTime(){
        int total = 0;
        int average = 0;
        for (Queue queue : queues) {
            total += queue.Statistics();
        }
        average = total / queues.size();
        System.out.println(average);
    }


    public synchronized ArrayList<Queue> getQueues() {
        return queues;
    }

    public interface Strategy {
        void addClient(ArrayList<Queue> queues, Client client);
    }

    public class ConcreteStrategyTime implements Strategy {

        @Override
        public synchronized void addClient(ArrayList<Queue> queues, Client client) {
            Queue minTimeQueue = queues.get(0);
            for (Queue queue : queues) {
                if (queue.getWaitingPeriod().get() < minTimeQueue.getWaitingPeriod().get()) {
                    minTimeQueue = queue;
                }
            }
            minTimeQueue.addClientToQueue(client);
        }
    }


    public class shortestQueueSstrategy implements Strategy {
        @Override
        public synchronized void addClient(ArrayList<Queue> queues, Client client) {
            Queue shortestQueue = queues.get(0);
            for (Queue queue : queues) {
                if (queue.getClients().size() < shortestQueue.getClients().size()) {
                    shortestQueue = queue;
                }
            }
            shortestQueue.addClientToQueue(client);
        }
    }
}
