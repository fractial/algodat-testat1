package dev.recrate;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Testat1Test {

    @Test
    void defaultConstructorHasLengthZero() {
        assertEquals(0, new SparseVector().getLength());
    }

    @Test
    void constructorSetsLength() {
        assertEquals(5, new SparseVector(5).getLength());
        assertEquals(0, new SparseVector(0).getLength());
    }

    @Test
    void newVectorIsAllZeros() {
        SparseVector v = new SparseVector(5);
        for (int i = 0; i < 5; i++) assertEquals(0.0, v.getElement(i));
    }

    @Test
    void setAndGetElement() {
        SparseVector v = new SparseVector(10);
        v.setElement(3, 1.5);

        assertEquals(1.5, v.getElement(3), 0.0);
        assertEquals(0.0, v.getElement(4), 0.0);
    }

    @Test
    void removeMiddleElement() {
        SparseVector v = new SparseVector(10);
        v.setElement(1, 1.0);
        v.setElement(4, 4.0);
        v.setElement(8, 8.0);
        v.removeElement(4);

        assertEquals(0.0, v.getElement(4), 0.0);

        SparseVector v2 = new SparseVector(10);
        v2.setElement(1, 1.0);
        v2.setElement(8, 8.0);

        assertTrue(v.equals(v2));
    }

    @Test
    void removeHeadElement() {
        SparseVector v = new SparseVector(10);
        v.setElement(1, 1.0);
        v.setElement(8, 8.0);
        v.removeElement(1);

        SparseVector v2 = new SparseVector(10);
        v2.setElement(8, 8.0);

        assertTrue(v.equals(v2));
    }

    @Test
    void removeLastElement() {
        SparseVector v = new SparseVector(10);
        v.setElement(8, 8.0);
        v.removeElement(8);
        assertTrue(v.equals(new SparseVector(10)));
        assertEquals(10, v.getLength());
    }

    @Test
    void removeLastExistingElement() {
        SparseVector v = new SparseVector(10);
        v.setElement(8, 8.0);
        v.removeElement(5);

        SparseVector v2 = new SparseVector(10);
        v2.setElement(8, 8.0);

        assertTrue(v.equals(v2));

        SparseVector v3 = new SparseVector(10);
        v3.removeElement(3);

        assertTrue(v3.equals(new SparseVector(10)));
    }
}