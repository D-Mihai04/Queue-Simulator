package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DataView extends JFrame {
    private final JLabel nrClients = new JLabel("Enter number of clients:");
    private final JTextField nrClientsText = new JTextField(2);
    private final JLabel nrQueues = new JLabel("Enter number of queues:");
    private final JTextField nrQueuesText = new JTextField(2);
    private final JLabel minArrivalTime = new JLabel("Enter min arrival time:");
    private final JTextField minArrivalTimeText = new JTextField(2);
    private final JLabel maxArrivalTime = new JLabel("Enter max arrival time:");
    private final JTextField maxArrivalTimeText = new JTextField(2);
    private final JLabel minServiceTime = new JLabel("Enter minimum service time:");
    private final JTextField minServiceTimeText = new JTextField(2);
    private final JLabel maxServiceTime = new JLabel("Enter maximum service time:");
    private final JTextField maxServiceTimeText = new JTextField(2);
    private final JButton generateClients = new JButton("Start simulation");
    private final JLabel totalSimTimeText = new JLabel("Enter Total time:");
    private final JTextField totalSimTime = new JTextField(2);
    private final JCheckBox seeRealTime = new JCheckBox("See real time");
    private final JLabel chooseStrategy = new JLabel("Choose strategy:");
    private final JComboBox<String> chosenStrategy = new JComboBox<>(new String[] {"Time" , "ShortestQueue"});



    public DataView() {
        setTitle("Queue manager");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        chosenStrategy.setMaximumSize(new Dimension(150, 30));

        addField(mainPanel, nrClients, nrClientsText);
        addField(mainPanel, nrQueues, nrQueuesText);
        addField(mainPanel, minArrivalTime, minArrivalTimeText);
        addField(mainPanel, maxArrivalTime, maxArrivalTimeText);
        addField(mainPanel, minServiceTime, minServiceTimeText);
        addField(mainPanel, maxServiceTime, maxServiceTimeText);
        addField(mainPanel, totalSimTimeText, totalSimTime);
        // mainPanel.add(seeRealTime);
        // mainPanel.add(chooseStrategy);

        mainPanel.add(chosenStrategy);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(generateClients);
        buttonPanel.add(chooseStrategy);
        buttonPanel.add(chosenStrategy);
        buttonPanel.add(seeRealTime);
        mainPanel.add(buttonPanel);

        add(mainPanel, BorderLayout.CENTER);


        seeRealTime.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (seeRealTime.isSelected()) {
                    openNewPage();
                }
            }
        });

        setVisible(true);
    }

    private void addField(JPanel panel, JLabel label, JTextField textField) {
        JPanel fieldPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fieldPanel.add(label);
        fieldPanel.add(textField);
        panel.add(fieldPanel);
    }

    public String getNrClients() {
        return nrClientsText.getText();
    }

    public String getNrQueues() {
        return nrQueuesText.getText();
    }

    public String getMinArrivalTime() {
        return minArrivalTimeText.getText();
    }

    public String getMaxArrivalTime() {
        return maxArrivalTimeText.getText();
    }

    public String getMinServiceTime() {
        return minServiceTimeText.getText();
    }

    public String getMaxServiceTime() {
        return maxServiceTimeText.getText();
    }

    public void generateClients(ActionListener actionListener) {
        generateClients.addActionListener(actionListener);
    }

    public String getTotalSimTime() {
        return totalSimTime.getText();
    }


    private void openNewPage() {
        new RealTimeView();
    }
    public String getStrategy(){
        return (String) chosenStrategy.getSelectedItem();
    }


}
