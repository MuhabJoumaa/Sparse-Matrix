package org.example;

import java.util.ArrayList;
import java.util.List;

public class SparseMatrix {
    private final int m, n;
    private Node head;

    public SparseMatrix(final int m, final int n) {
        this.m = m;
        this.n = n;
        this.head = null;
    }

    public void add(final int row, final int col, final int value) {
        if (value == 0) return;
        Node newNode = new Node(row, col, value);
        if (this.head == null) this.head = newNode;
        else {
            Node temp = this.head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
    }

    public void rearrange(final int b) {
        List<int[]> nonZeroEntries = new ArrayList<>(this.m * this.n);
        List<Integer> greater = new ArrayList<>(), equal = new ArrayList<>(), lesser = new ArrayList<>();
        Node current = this.head;
        while (current != null) {
            nonZeroEntries.add(new int[]{current.row, current.col});
            if (current.value > b) {
                greater.add(current.value);
            } else if (current.value == b) {
                equal.add(current.value);
            } else {
                lesser.add(current.value);
            }
            current = current.next;
        }
        this.head = null;
        int positionIndex = 0;
        for (Integer value : greater) {
            int[] position = nonZeroEntries.get(positionIndex++);
            this.add(position[0], position[1], value);
        }
        for (Integer value : equal) {
            int[] position = nonZeroEntries.get(positionIndex++);
            this.add(position[0], position[1], value);
        }
        for (Integer value : lesser) {
            int[] position = nonZeroEntries.get(positionIndex++);
            add(position[0], position[1], value);
        }
    }

    public void printMatrix() {
        for (int i = 0; i < this.m; i++) {
            for (int j = 0; j < this.n; j++) {
                Node current = this.findNodeValueAt(i, j);
                if (current != null) {
                    System.out.printf(current.value + " ");
                } else System.out.print("0 ");
            }
            System.out.println();
        }
    }

    private Node findNodeValueAt(final int row, final int col) {
        Node current = this.head;
        while (current != null) {
            if (current.row == row && current.col == col) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    private static class Node {
        int row, col, value;
        Node next;

        Node(final int row, final int col, final int value) {
            this.row = row;
            this.col = col;
            this.value = value;
            this.next = null;
        }
    }
}
