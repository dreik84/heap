package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PriorityQTest {

    @Test
    void testOfferPoll() {
        PriorityQ priorityQ = new PriorityQ(10);

        priorityQ.offer(10);
        priorityQ.offer(15);
        priorityQ.offer(12);

        assertEquals(15, priorityQ.poll().getKey());
        assertEquals(12, priorityQ.poll().getKey());
        assertEquals(10, priorityQ.poll().getKey());
    }
}