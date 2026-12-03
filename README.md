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

