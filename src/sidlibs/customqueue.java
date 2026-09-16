package sidlibs;


public class customqueue {

    public int[] arr;
    public int end;

    public customqueue(int capacity) {
        arr = new int[capacity];
        end = 0;
    }

    public void insert(int x) {
        if (isFullQ()) {
            System.out.println("Queue Overflow: "+ x +" could not be added");
            return;
        }
        arr[end++] = x;
    }

    public int remove() {
        if (isEmptyQ()){
            System.out.println("Queue Underflow: remove could net be performed");
            return -1;
        }

        // Pick up the first element on the front of the queue
        int removed = arr[0];

        // Shifting all the elements by one
        for (int i = 1; i < end; i++) {
            arr[i-1] = arr[i];
        }
        end--;
        return removed;
    }

    public int front() {
        if (isEmptyQ()){
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[0];
    }

    public void display() {
        if (isEmptyQ()){
            System.out.println("Queue is empty");
            return;
        }
        for (int i = 0; i < end; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("End");
    }

    public boolean isEmptyQ() {
        return end == 0;
    }

    public boolean isFullQ() {
        return end == arr.length;
    }

}
