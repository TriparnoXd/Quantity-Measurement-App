# Quantity Measurement Application

An object-oriented Java application designed to handle length measurement conversions and equality checks. This project demonstrates the evolution of clean code practices, starting from basic object equality to refactoring for the **DRY (Don't Repeat Yourself)** principle using Enums and a Generic Quantity class.

---

## 🚀 Features

* **Precise Equality:** Compares measurements using `Double.compare()` to handle floating-point precision.
* **Type Safety:** Ensures that only valid length units are compared.
* **Cross-Unit Support:** Seamlessly compares different units (e.g., 1 Foot to 12 Inches).
* **Immutability:** Measurement objects are immutable, ensuring thread safety and data integrity.
* **Unit Conversion:** Centralized conversion logic using a scalable Enum-based architecture.

---

## 🛠 Project Evolution (Use Cases)

### UC1: Feet Measurement Equality
Initial implementation focused on overriding the `equals()` method for a specific unit (Feet), ensuring reflexive, symmetric, and transitive properties.

### UC2: Inches Measurement Equality
Expanded the application to support `Inches`. This stage highlighted the disadvantage of code duplication when creating separate classes for every new unit.

### UC3: Generic Quantity Class (DRY Principle)
Refactored the codebase to eliminate redundancy. Introduced a `Unit` Enum and a single `Quantity` class.
* **Base Unit:** All measurements are normalized to a base unit (Inches) before comparison.
* **Scalability:** Adding new units (like Yards or Centimeters) now requires adding only one line to the Enum.

---

## 💻 Implementation Details

### Core Classes
* **`QuantityMeasurementApp`**: The main entry point and wrapper class.
* **`Unit` (Enum)**: Contains unit constants and their respective conversion factors relative to the base unit.
* **`Quantity`**: A generic class that stores a numerical `value` and a `Unit` type.

### The Equality Logic
The application overrides the standard `equals()` method to perform value-based comparison:
1.  **Reference Check:** `this == obj`
2.  **Null & Type Check:** `obj == null || getClass() != obj.getClass()`
3.  **Normalization:** Both values are multiplied by their unit's `conversionFactor`.
4.  **Comparison:** `Double.compare()` checks the normalized values.

---

## 🧪 Testing

The project includes a comprehensive JUnit test suite covering:
* **Same Unit Equality:** (1.0 ft == 1.0 ft)
* **Cross-Unit Equality:** (1.0 ft == 12.0 inch)
* **Inequality Handling:** (1.0 ft != 1.0 inch)
* **Null Safety:** Ensuring comparisons with `null` return `false`.
* **Reflexivity:** Ensuring an object equals itself.

### Example Test Case
```java
@Test
public void given1FeetAnd12Inches_WhenCompared_ShouldReturnTrue() {
    Quantity feet = new Quantity(1.0, Unit.FEET);
    Quantity inches = new Quantity(12.0, Unit.INCHES);
    Assert.assertTrue(feet.equals(inches));
}
```

---

## 📘 Concepts Learned
* **Object-Oriented Design:** Encapsulation and Abstraction.
* **DRY Principle:** Reducing maintenance burden through generic logic.
* **Java Enums:** Using constants with behavior/data.
* **Refactoring:** Transitioning from specific implementations to generalized solutions.