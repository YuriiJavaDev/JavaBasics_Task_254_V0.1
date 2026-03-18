# Smart Home: Boolean State Management (JavaBasics_Task_254_V0.1)

## 📖 Description
In IoT and Smart Home systems, binary states (on/off, true/false) are fundamental. This project demonstrates **Boolean Encapsulation**. A key takeaway here is the Java naming convention: while numeric types use `get`, boolean fields use the `is` prefix for their getters. By encapsulating the `isCurrentlyOn` field, we provide a clean interface for the `SmartLamp` object, allowing the system to toggle and query its status securely.

## 📋 Requirements Compliance
- **Boolean Naming Convention**: Implemented `isCurrentlyOn()` instead of `getCurrentlyOn()`.
- **Encapsulation**: State is stored in a `private boolean` field.
- **Default Initialization**: Used a constructor to ensure a predictable starting state (OFF).
- **State Toggling**: Provided a setter to modify the lamp's condition.

## 🚀 Architectural Stack
- Java 8+ (Encapsulation, Boolean Logic, JavaBeans Naming Standards)

## 🏗️ Implementation Details
- **SmartLamp**: The Model. Represents a physical device with a toggleable state.
- **Solution**: The Controller. Interacts with the device through its public API.

## 📋 Expected result
```text
true
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_254/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                  ├── SmartLamp.java
    │                  └── Solution.java
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class Solution {

    public static void main(String[] args) {

        SmartLamp lamp = new SmartLamp();

        lamp.setCurrentlyOn(true);

        System.out.println(lamp.isCurrentlyOn());
    }
}
```
```java
package com.yurii.pavlenko;

public class SmartLamp {
    private boolean isCurrentlyOn;

    public SmartLamp() {
        this.isCurrentlyOn = false;
    }

    public boolean isCurrentlyOn() {
        return isCurrentlyOn;
    }

    public void setCurrentlyOn(boolean newState) {
        this.isCurrentlyOn = newState;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
