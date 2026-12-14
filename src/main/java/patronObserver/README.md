# Observer Pattern - Stock Market Notification System

## What is the Observer Pattern?

The Observer Pattern is a design pattern where an object (the Observable) notifies other objects (the Observers) when something changes. The Observable does not need to know anything about the Observers, only that they can receive a message.

## What does this project do?

This project simulates a stock market. A StockAgent (Observable) notifies several StockBrokerAgency objects (Observers) every time the stock market goes up or down.

## Project structure

| File | Role |
|------|------|
| Observer.java | Interface with the update(String message) method. |
| StockAgent.java | Observable. Keeps the list of observers and notifies them. |
| StockBrokerAgency.java | Concrete observer. Prints the notification. |
| StockAgentTest.java | Unit tests for the system. |

## How it works

1. Create a StockAgent.
2. Create one or more StockBrokerAgency objects.
3. Add the agencies to the agent with addObserver(...).
4. Call stockMarketUp(value) or stockMarketDown(value).
5. The agent sends a message to every observer.
6. Each observer prints the message.
7. You can remove an observer with removeObserver(...).

## Example

    StockAgent agent = new StockAgent();

    Observer alpha = new StockBrokerAgency("Alpha Brokers");
    Observer zenith = new StockBrokerAgency("Zenith Investments");

    agent.addObserver(alpha);
    agent.addObserver(zenith);

    agent.stockMarketUp(150.75);
    agent.stockMarketDown(145.50);

Output:

    Alpha Brokers received notification: Stock market went UP to 150.75
    Zenith Investments received notification: Stock market went UP to 150.75
    Alpha Brokers received notification: Stock market went DOWN to 145.50
    Zenith Investments received notification: Stock market went DOWN to 145.50

## Tests

The tests use JUnit 5. They check that:

- Observers receive the correct messages when the market goes up or down.
- An observer stops receiving messages after removeObserver(...).

To capture the console output, the tests redirect System.out to a ByteArrayOutputStream, call flush() to make sure all text is written, and then read the result with toString().

## Why use the Observer Pattern here?

- The StockAgent does not know the concrete observer classes.
- You can add new observers without changing the StockAgent code.
- Observers can be added or removed at runtime.
- The components are loosely coupled.