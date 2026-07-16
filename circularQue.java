public class circularQue {


    public static void main(String[] args) {
        circularQue que = new circularQue(5);
        que.enqueue(1);
        que.enqueue(2);
        que.enqueue(3);
        que.enqueue(4);
        que.enqueue(5);
        System.out.println(que.dequeue());
        System.out.println(que.front());
        System.out.println(que.rear());
    }
    
    int[] arr;
    int front;
    int rear;
    int size;
    int capacity;
    
    
    public circularQue(int k) {

        capacity = k;
        arr = new int[k];

        front = 0;
        rear = 0; 
        size = 0;
    }

    public boolean enqueue(int value) {

        if (isFull())
            return false;

        arr[rear] = value;

        rear = (rear + 1) % capacity;

        size++;

        return true;
    }

    public int dequeue() {

        if (isEmpty())
            return -1;

        int val = arr[front];

        front = (front + 1) % capacity;

        size--;

        return val;
    }

    public int front() {

        if (isEmpty())
            return -1;

        return arr[front];
    }

    public int rear() {

        if (isEmpty())
            return -1;

        return arr[(rear - 1 + capacity) % capacity];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
}
