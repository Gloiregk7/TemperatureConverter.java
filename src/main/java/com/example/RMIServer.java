package com.example;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIServer {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(1099);
            TemperatureConverter converter = new TemperatureConverterImpl();
            registry.rebind("TemperatureService", converter);

            System.out.println("RMI Temperature Server is running on port 1099...");
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}