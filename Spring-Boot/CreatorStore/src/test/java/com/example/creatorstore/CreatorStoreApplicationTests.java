package com.example.creatorstore;

import com.example.creatorstore.entities.Order;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
class CreatorStoreApplicationTests {

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void contextLoads() {
    }

    @Test
    void orderItemsDeserializeWithTheirParentOrder() throws Exception {
        Order order = objectMapper.readValue("{\"orderItems\":[{}]}", Order.class);

        Assertions.assertSame(order, order.getOrderItems().get(0).getOrder());
    }
}
