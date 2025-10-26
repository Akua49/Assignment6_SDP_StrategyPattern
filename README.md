# Strategy Pattern - Payment System UML Diagram

classDiagram
    %% Interface definition
    class PaymentStrategy {
        <<interface>>
        +processPayment(amount: double) boolean
        +getPaymentMethod() String
    }

    %% Concrete strategy implementations
    class CreditCardPayment {
        -cardNumber: String
        -cardHolder: String
        +CreditCardPayment(cardNumber: String, cardHolder: String)
        +processPayment(amount: double) boolean
        +getPaymentMethod() String
        -validateCard() boolean
    }

    class PayPalPayment {
        -email: String
        +PayPalPayment(email: String)
        +processPayment(amount: double) boolean
        +getPaymentMethod() String
    }

    class CryptoPayment {
        -walletAddress: String
        -cryptoType: String
        +CryptoPayment(walletAddress: String, cryptoType: String)
        +processPayment(amount: double) boolean
        +getPaymentMethod() String
    }

    %% Context class
    class PaymentProcessor {
        -paymentStrategy: PaymentStrategy
        +setPaymentStrategy(strategy: PaymentStrategy) void
        +executePayment(amount: double) boolean
    }

    %% Demo/Client class
    class PaymentDemo {
        +main(args: String[]) void
    }

    %% Relationships
    PaymentStrategy <|.. CreditCardPayment : implements
    PaymentStrategy <|.. PayPalPayment : implements
    PaymentStrategy <|.. CryptoPayment : implements
    
    PaymentProcessor o-- PaymentStrategy : uses
    PaymentDemo --> PaymentProcessor : creates
    PaymentDemo --> CreditCardPayment : creates
    PaymentDemo --> PayPalPayment : creates
    PaymentDemo --> CryptoPayment : creates

    note for PaymentProcessor "Context class that delegates\nto current strategy"
    note for PaymentStrategy "Common interface for all\npayment algorithms"
