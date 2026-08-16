package com.example;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            TemperatureConverter converter = (TemperatureConverter) registry.lookup("TemperatureService");

            double celsius = 25.0;
            double fahrenheit = converter.celsiusToFahrenheit(celsius);

            System.out.println(celsius + "°C = " + fahrenheit + "°F");
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }
}