# Weather Sensor (JavaBasics_Task_78_V0.1)

## 📖 Description
This project simulates a data overflow scenario in a legacy weather sensor. It investigates the behavior of **narrowing primitive conversion** when an `int` value exceeds the 8-bit capacity of a `byte`, leading to unexpected results due to bit truncation and the two's complement representation.

## 📋 Requirements Compliance
Task 78:
**Demonstrate data loss and overflow by casting an int (200) to a byte.**

**Requirements:**
- Declare `int currentCityTemperature = 200`.
- Perform an explicit cast to `byte` and store it in `sensorReading`.
- Output the resulting `byte` value to the console.
- Anticipate and analyze the overflow result.

## 🚀 Architectural Stack
- **Integer Overflow**: Understanding the circular nature of primitive types in Java.
- **Binary Representation**: Exploring how 32-bit integers are truncated to 8-bit bytes.

## 🏗️ Implementation Details
- **The Byte Limit**: A `byte` in Java is signed and has a range of `-128` to `127`.
- **The Overflow Logic**: When the value `200` is cast to a `byte`, Java takes the last 8 bits of the integer. In binary, `200` is `11001000`. Since the first bit is `1`, it is interpreted as a negative number in two's complement, resulting in `-56`.

## 📋 Expected result
```text
Sensor reading: -56
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── WeatherSensor.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class WeatherSensor {
    public static void main(String[] args) {
        int currentCityTemperature = 200;
        byte sensorReading = (byte) currentCityTemperature;

        System.out.println("Sensor reading: " + sensorReading);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
