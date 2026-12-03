# Brewtiful Coffee Orders - Decorator Pattern

Lab seatwork: calculating the cost and ingredients of customized coffee orders using the **Decorator design pattern** (Java).

## Class Diagram

```mermaid
classDiagram
    class Coffee {
        <<interface>>
        +getDescription() String
        +getCost() double
    }
    class BlackCoffee {
        +getDescription() String
        +getCost() double
    }
    class CoffeeDecorator {
        <<abstract>>
        -wrappedCoffee : Coffee
        +getDescription() String
        +getCost() double
    }
    class Milk {
        +getDescription() String
        +getCost() double
    }
    class CaramelSyrup {
        +getDescription() String
        +getCost() double
    }
    Coffee <|.. BlackCoffee
    Coffee <|.. CoffeeDecorator
    CoffeeDecorator o-- Coffee : wraps
    CoffeeDecorator <|-- Milk
    CoffeeDecorator <|-- CaramelSyrup
```

## Components

| Role | Class | Notes |
|---|---|---|
| Component interface | `Coffee` | `getDescription()`, `getCost()` |
| Concrete component | `BlackCoffee` | ₱100.00 |
| Decorator abstraction | `CoffeeDecorator` | Holds the wrapped `Coffee` |
| Concrete decorator | `Milk` | +₱25.00 |
| Concrete decorator | `CaramelSyrup` | +₱40.00 |

## Run

```
javac *.java
java Main
```

## Sample Output

```
Black Coffee -> ₱100.00
Black Coffee, Milk -> ₱125.00
Black Coffee, Milk, Caramel Syrup -> ₱165.00
Black Coffee, Caramel Syrup, Caramel Syrup -> ₱180.00
```
