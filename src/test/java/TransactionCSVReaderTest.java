import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransactionCSVReaderTest {
    @Test
    public void testReadCSV() {
        List<Transaction> list = TransactionCSVReader.readTransactions("https://informer.com.ua/dut/java/pr2.csv");

        assertEquals(26, list.size());
        assertEquals("05-12-2023", list.get(0).getDate());
        assertEquals(-7850.0, list.get(0).getAmount());
        assertEquals("Сільпо", list.get(0).getDescription());
    }
}
