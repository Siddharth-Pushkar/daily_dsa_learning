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

    public boolean isEmptyQ() {
        return end == 0;
    }

    public boolean isFullQ() {
        return end == arr.length;
    }

}
