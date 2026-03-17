public class Recursion  {
    public static void main(String[] args) {
        System.out.println(fibona(6));
    }
    static int fibona(int n ){
        if(n<2) {
            return n;
        }
            return fibona(n-1)+fibona(n-2);
        }


 
    }


