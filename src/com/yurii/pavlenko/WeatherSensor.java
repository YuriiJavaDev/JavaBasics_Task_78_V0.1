package com.yurii.pavlenko;

/**
 * WeatherSensor: Simulates data processing from a legacy weather sensor.
 * Demonstrates the consequences of integer overflow when narrowing
 * an int value that exceeds the byte data type's range (-128 to 127).
 */
public class WeatherSensor {
    public static void main(String[] args) {
        // Current temperature in the city (beyond normal limits)
        int currentCityTemperature = 200;

        // Narrowing conversion: Casting int to byte knowing it will cause overflow
        // A byte can only hold values from -128 to 127
        byte sensorReading = (byte) currentCityTemperature;

        // Displaying the unexpected result from the legacy sensor
        System.out.println("Sensor reading: " + sensorReading);
    }
}