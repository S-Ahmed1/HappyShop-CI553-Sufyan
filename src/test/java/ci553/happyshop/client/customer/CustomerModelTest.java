package ci553.happyshop.client.customer;

import ci553.happyshop.catalogue.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerModelTest {

    @Test
    void addSameProductTwice_mergesQuantity() {
        CustomerModel model = new CustomerModel();

        Product p = new Product("0001", "TV", "0001.jpg", 269.00, 100);

        model.setTheProductForTest(p);
        model.addToTrolley();

        model.setTheProductForTest(p);
        model.addToTrolley();

        assertEquals(1, model.getTrolley().size(),
                "Same product should merge into one trolley entry");

        assertEquals(2, model.getTrolley().get(0).getOrderedQuantity(),
                "Quantity should increase when same product is added twice");
    }
    @Test
    void addTwoDifferentProducts_keepsTwoEntries() {
        CustomerModel model = new CustomerModel();

        Product p1 = new Product("0001", "TV", "0001.jpg", 269.00, 100);
        Product p2 = new Product("0002", "Radio", "0002.jpg", 29.99, 100);

        model.setTheProductForTest(p1);
        model.addToTrolley();

        model.setTheProductForTest(p2);
        model.addToTrolley();

        assertEquals(2, model.getTrolley().size(),
                "Different products should remain as separate trolley entries");
    }

}

