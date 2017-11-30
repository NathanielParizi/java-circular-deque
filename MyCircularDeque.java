public final class MyCircularDeque {
    private final int[] buffer;
    private int front;
    private int afterRear;
    private int size;

    public MyCircularDeque(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        buffer = new int[capacity];
    }

    public boolean insertFront(int value) {
        if (isFull()) return false;
        front = previous(front);
        buffer[front] = value;
        size++;
        return true;
    }

    public boolean insertLast(int value) {
        if (isFull()) return false;
        buffer[afterRear] = value;
        afterRear = next(afterRear);
        size++;
        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) return false;
        front = next(front);
        size--;
        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) return false;
        afterRear = previous(afterRear);
        size--;
        return true;
    }

    public int getFront() {
        return isEmpty() ? -1 : buffer[front];
    }

    public int getRear() {
        return isEmpty() ? -1 : buffer[previous(afterRear)];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == buffer.length;
    }

    private int next(int index) {
        return index == buffer.length - 1 ? 0 : index + 1;
    }

    private int previous(int index) {
        return index == 0 ? buffer.length - 1 : index - 1;
    }

    public static void main(String[] args) {
        MyCircularDeque deque = new MyCircularDeque(3);
        deque.insertLast(20);
        deque.insertFront(10);
        deque.insertLast(30);
        System.out.println(deque.insertFront(5));
        deque.deleteLast();
        deque.insertFront(5);
        System.out.println(deque.getFront());
        System.out.println(deque.getRear());
    }
}
