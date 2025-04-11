package org.example;

import BusinessLogic.SimulationManager;

import GUI.DataView;
import GUI.RealTimeView;

public class Main {
    public static void main(String[] args) {

        DataView view = new DataView();
        RealTimeView view2 = new RealTimeView();
        SimulationManager simulationManager = new SimulationManager(view,view2);
        Thread simulationThread = new Thread(simulationManager);
        simulationThread.start();
    }
}
