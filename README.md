# Rethinking Design Patterns in Modern Java

Sample code for the article [docs/rethinking-design-patterns.md](docs/rethinking-design-patterns.md).

Five patterns (Factory, Visitor, Builder, Decorator and Strategy), each implemented twice over the same
payments domain:

- `classic`: the textbook object-oriented version
- `modern`: the same idea using records, sealed interfaces, pattern matching and functions

The tests in each pattern package check that both versions produce the same results.

## Layout

```
com.coriander.sample.designpatterns
├── domain/      sealed Payment: CardPayment, BankTransfer, WalletPayment, GiftCardPayment
├── factory/     classic: PaymentFactory (switch)        modern: PaymentMethod enum holding functions
├── visitor/     classic: accept() + PaymentVisitor      modern: exhaustive switch, record patterns, guards
│                modern/preview: primitive patterns (JEP 507, preview in Java 25)
├── builder/     classic: mutable CheckoutBuilder        modern: Checkout record + CheckoutSteps
├── decorator/   classic: Chargeable wrappers            modern: withAmount + UnaryOperator<Payment>
└── strategy/    classic: FraudScreeningStrategy + context   modern: Function<Payment, RiskDecision>
```

## Build

Requires JDK 25. `--enable-preview` is turned on in the pom only because of
`visitor.modern.preview.SettlementBands`.

```
./mvnw test
```
