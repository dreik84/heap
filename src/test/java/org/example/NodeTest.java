package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NodeTest {

    @Test
    void testSetGetKey() {
        int key = 5;
        Node node = new Node(key);

        assertEquals(key, node.getKey());

        int newKey = 9;
        node.setKey(newKey);

        assertEquals(newKey, node.getKey());
    }
}