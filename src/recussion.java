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

    static void recussion(int n){

        if (n > 10){
            return;
        }
        System.out.println(n + " ");
        recussion(n+1);
    }

    public static void main(String[] args) {
        recussion(1);
    }
}
