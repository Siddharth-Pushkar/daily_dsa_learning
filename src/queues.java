import java.util.LinkedList;
import java.util.Queue;
import java.util.Deque;
import sidlibs.customqueue;


public class queues {

    public static void main(String[] args) {


//        Queue<Integer> myqueue = new LinkedList<>();
//        // Adding elements here in the queues
//        myqueue.add(7);
//        myqueue.add(6);
//        myqueue.add(5);
//        myqueue.add(4);
//        myqueue.add(3);
//        myqueue.add(2);
//
//        // Look into the whatever is the front of the queues
//        System.out.println(myqueue.peek());
//        System.out.println(myqueue.remove());
//        System.out.println(myqueue.peek());
//        System.out.println(myqueue.remove());
//        System.out.println(myqueue.peek());
////      Here in the result the answer here is 7
////      That means first element that will be processed is 7 and in the last is 2. LILO


//        Deque<Integer> deque = new LinkedList<>();
//        // This is the declaration of Deque aka Deck.
//        deque.addFirst(1);
//        deque.addFirst(2);


//        Alright, now that the custom queue has been created
//        We can test it here now

        customqueue que = new customqueue(5);

        que.insert(7);
        que.insert(2);
        que.insert(9);
        que.insert(8);
        que.insert(4);

        System.out.println(que.front());
        que.display();
        que.remove();
        que.remove();
        que.remove();

        que.insert(1);
        System.out.println(que.isEmptyQ());
        System.out.println(que.front());
        que.display();



    }
}
