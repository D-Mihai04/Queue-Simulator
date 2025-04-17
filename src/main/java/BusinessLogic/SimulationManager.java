package BusinessLogic;
import GUI.DataView;
import GUI.RealTimeView;
import Model.Client;
import Model.Queue;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

public class SimulationManager implements Runnable {
    public int timeLimit;
    public int nrClients;
    public int minArrivalTime;
    public int maxArrivalTime;
    public int minServiceTime;
    public int maxServiceTime;
    ArrayList<Client> clients = new ArrayList<>();
    private DataView view;
    RealTimeView realTimeView;
    private BufferedWriter writer;
    private Scheduler scheduler;
    int currentTime = 0;




    public SimulationManager(DataView view, RealTimeView realTimeView) {
        this.view = view;
        this.realTimeView  = realTimeView;
        this.view.generateClients(new GenerateClients());
    }

    public void generateNRandomClients() {
        nrClients = Integer.parseInt(view.getNrClients());
        minArrivalTime = Integer.parseInt(view.getMinArrivalTime());
        maxArrivalTime = Integer.parseInt(view.getMaxArrivalTime());
        minServiceTime = Integer.parseInt(view.getMinServiceTime());
        maxServiceTime = Integer.parseInt(view.getMaxServiceTime());
        timeLimit = Integer.parseInt(view.getTotalSimTime());

        for (int i = 1; i <= nrClients; i++) {
            Client client = new Client(i);
            client.createRandomClient(minArrivalTime, maxArrivalTime, minServiceTime, maxServiceTime);
            clients.add(client);
        }
    }

    public void printClients(ArrayList<Client> clients) {
        for (Client client : clients) {
            System.out.println("Client with id: " + client.getId() + " has arrival time: " + client.getArrivalTime()
                    + " and service time: " + client.getServiceTime());
        }
    }

    void sortClientsByArrivalTime() {
        clients.sort(Comparator.comparingInt(Client::getArrivalTime));
    }

    public synchronized void writeClientsToFile() {
        try {
            writer = new BufferedWriter(new FileWriter("queues.txt"));
            for (Client client : clients) {
                writer.write("Client with id: " + client.getId() + " has arrival time: " + client.getArrivalTime()
                        + " and service time: " + client.getServiceTime());
                writer.newLine();
            }
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }





    public synchronized void simLog(int currentTime) {
        try {
            writer.write("Current time: " + currentTime + "\n");
            realTimeView.updateText("Current time: " + currentTime);

            writer.write("Waiting clients:\n");
            realTimeView.updateText("Waiting clients:");
            for (Client client : clients) {
                if (client.getArrivalTime() > currentTime) {
                    String clientInfo = "(" + client.getId() + " , " + client.getArrivalTime() + " , "
                            + client.getServiceTime()+ ")";
                    writer.write(clientInfo + "; ");
                    realTimeView.updateText(clientInfo);
                }
            }
            writer.newLine();

            String queuesInfo = scheduler.printQueues();
            writer.write(queuesInfo + "\n");
            realTimeView.updateText(queuesInfo);

            System.out.println("Current time: " + currentTime);
            System.out.println("Waiting clients:");
            for (Client client : clients) {
                if (client.getArrivalTime() > currentTime) {
                    System.out.println("(" + client.getId() + " , " + client.getArrivalTime()
                            + ")" + client.getServiceTime());
                }
            }
            System.out.println(queuesInfo);

            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    private void stopAllQueues() {
        for (Queue queue : scheduler.getQueues()) {
            queue.stopQueue();
        }
    }

    @Override
    public void run() {
        for (Client client : clients) {
            realTimeView.updateText("Client id: " + client.getId() + " - Arrival Time: "
                    + client.getArrivalTime() + " Service Time: " + client.getServiceTime());
        }
        while (currentTime < timeLimit) {
            for (Client client : clients) {
                if (client.getArrivalTime() == currentTime) {
                    scheduler.dispatchClient(client);
                }
            }

            simLog(currentTime);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }

            currentTime++;
        }

        stopAllQueues();

        try {
            if (writer != null) {
                writer.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    class GenerateClients implements java.awt.event.ActionListener {
        @Override
        public void actionPerformed(java.awt.event.ActionEvent e) {
            int numberQueues = Integer.parseInt(view.getNrQueues());
            scheduler = new Scheduler(numberQueues);
            generateNRandomClients();
            sortClientsByArrivalTime();
            writeClientsToFile();
            printClients(clients);
            //realTimeView.updateView("a");
            new Thread(SimulationManager.this).start();
        }
    }

//    class seeInRealTime implements java.awt.event.ActionListener {
//        @Override
//        public void actionPerformed(java.awt.event.ActionEvent e) {
//            new RealTimeView();
//        }
//    }
}
