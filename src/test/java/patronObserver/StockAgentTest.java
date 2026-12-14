package patronObserver;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class StockAgentTest {

    @Test
    void testStockAgentNotifications() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream bAOutputStream = new ByteArrayOutputStream();
        PrintStream capture = new PrintStream(bAOutputStream);
        System.setOut(capture);

        StockAgent stockAgent = new StockAgent();
        Observer alphaBrokers = new StockBrokerAgency("Alpha Brokers");
        Observer zenithInvestments = new StockBrokerAgency("Zenith Investments");

        stockAgent.addObserver(alphaBrokers);
        stockAgent.addObserver(zenithInvestments);

        stockAgent.stockMarketUp(150.75);
        stockAgent.stockMarketDown(145.50);

        capture.flush();
        System.setOut(originalOut);
        String output = bAOutputStream.toString();

        assertTrue(output.contains("Alpha Brokers received notification: Stock market went UP to 150.75"));
        assertTrue(output.contains("Zenith Investments received notification: Stock market went UP to 150.75"));
        assertTrue(output.contains("Alpha Brokers received notification: Stock market went DOWN to 145.50"));
        assertTrue(output.contains("Zenith Investments received notification: Stock market went DOWN to 145.50"));
    }

    @Test
    void testRemoveObserver() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream bAOutputStream = new ByteArrayOutputStream();
        PrintStream capture = new PrintStream(bAOutputStream);
        System.setOut(capture);

        StockAgent stockAgent = new StockAgent();
        Observer alphaBrokers = new StockBrokerAgency("Alpha Brokers");
        Observer zenithInvestments = new StockBrokerAgency("Zenith Investments");

        stockAgent.addObserver(alphaBrokers);
        stockAgent.addObserver(zenithInvestments);
        stockAgent.removeObserver(alphaBrokers);

        stockAgent.stockMarketUp(150.75);

        capture.flush();
        System.setOut(originalOut);
        String output = bAOutputStream.toString();

        assertFalse(output.contains("Alpha Brokers"));
        assertTrue(output.contains("Zenith Investments"));
    }

}