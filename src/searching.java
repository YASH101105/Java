import java.util.Scanner;

public class searching {
    public static void main(String[] args) {
        int[] arr = {12,14,1,56,16};
        Scanner in = new Scanner(System.in);
        System.out.println("ENTER THE ELEMENT WANT TO SEARCH");
        int element = in.nextInt();
        int ans = linearsearch(arr,element);
        System.out.println(ans);

    }
static int linearsearch(int[] arr  , int target){
        if (arr.length==0){
            return -1;
        }
    for (int index = 0; index <arr.length ; index++) {
        int element = arr[index];
        if (element == target) {
            return index;
        }

    }
    return-1;
}

}