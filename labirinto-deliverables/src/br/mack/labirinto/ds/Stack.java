package br.mack.labirinto.ds;

public class Stack<T> {
    private final T[] data;
    private int top = -1;

    @SuppressWarnings("unchecked")
    public Stack(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be > 0");
        data = (T[]) new Object[capacity];
    }

    public void push(T value) {
        if (isFull()) throw new IllegalStateException("Stack overflow");
        data[++top] = value;
    }

    public T pop() {
        if (isEmpty()) return null;
        T v = data[top];
        data[top--] = null;
        return v;
    }

    public T peek() {
        return isEmpty() ? null : data[top];
    }

    public boolean isEmpty() { return top == -1; }
    public boolean isFull() { return top == data.length - 1; }
    public int size() { return top + 1; }
    public int capacity() { return data.length; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = top; i >= 0; i--) { // mostrar top -> bottom
            sb.append(data[i]);
            if (i > 0) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
