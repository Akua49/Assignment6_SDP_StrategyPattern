classDiagram
    direction TB
    
    class PaymentStrategy {
        <<interface>>
        +processPayment(double) boolean
        +getPaymentMethod() String
    }
    
    class CreditCardPayment {
        -String cardNumber
        -String cardHolder
        +processPayment(double) boolean
        +getPaymentMethod() String
        -validateCard() boolean
    }
    
    class PayPalPayment {
        -String email
        +processPayment(double) boolean
        +getPaymentMethod() String
    }
    
    class CryptoPayment {
        -String walletAddress
        -String cryptoType
        +processPayment(double) boolean
        +getPaymentMethod() String
    }
    
    class PaymentProcessor {
        -PaymentStrategy strategy
        +setPaymentStrategy(PaymentStrategy) void
        +executePayment(double) boolean
    }
    
    PaymentStrategy <|.. CreditCardPayment
    PaymentStrategy <|.. PayPalPayment
    PaymentStrategy <|.. CryptoPayment
    PaymentProcessor o-- PaymentStrategy
