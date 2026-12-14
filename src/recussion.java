public class recussion {
//    static void print1(int n) {
//        System.out.println(n);
//        print2(2);
//    }
//    static void print2(int n) {
//        System.out.println(n);
//        print3(3);
//    }
//    static void print3(int n) {
//        System.out.println(n);
//        print4(4);
//    }
//    static void print4(int n) {
//        System.out.println(n);
//        print5(5);
//    }
//    static void print5(int n) {
//        System.out.println(n);
//    }

//    static void recursion(int n){
//        if (n > 10){
//            return;
//        }
//        System.out.println(n + " ");
//        recursion(n+1);
//    }

//    static int fibo(int n){
//        if (n < 2){      // Checking to see if the number has reached the end.
//            return n;
//        }
//        return fibo(n - 1) + fibo(n - 2);    // Here can are calling the function again as well as doing the iteration.
//    }

//    static  int count(int n){
//        if (n == 1){      // Checking to see if the number has reached the end.
//            return n;
//        }
//        System.out.println(n);
//        return count(n - 1);    // Here can are calling the function again as well as doing the iteration.
//    }

    static void count(int n){
        if (n == 1){
            System.out.println(n);
            return;
        }
        System.out.println(n);
        count(n-1);
    }
    
    public static void main(String[] args) {
//        System.out.println( fibo(7));
//        System.out.println(count(9));
        count(7);

    }
}