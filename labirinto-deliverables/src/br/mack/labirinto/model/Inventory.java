package br.mack.labirinto.model;

import br.mack.labirinto.ds.Stack;

public class Inventory {
    private final Stack<Character> keys;

    public Inventory(int capacity) {
        this.keys = new Stack<>(capacity);
    }

    public boolean addKey(char key) {
        if (keys.isFull()) return false;
        keys.push(key);
        return true;
    }

    public boolean openDoor(char door) {
        if (keys.isEmpty()) return false;
        Character top = keys.peek();
        if (top != null && Character.toLowerCase(top) == Character.toLowerCase(door)) {
            keys.pop();
            return true;
        }
        return false;
    }

    public boolean isFull() { return keys.isFull(); }
    public boolean isEmpty() { return keys.isEmpty(); }
    public int size() { return keys.size(); }

    @Override
    public String toString() {
        return keys.toString();
    }
}
