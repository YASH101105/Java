import java.util.Arrays;

public class Reverse {
    public static void main(String[] args) {
        int[] arr = {12,13,14,15,20,45};
        reverse(arr);
        System.out.println(Arrays.toString(arr));

    }
static int reverse(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while (start<end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    return start;
}
static int swap(int[] arr , int index1 , int index2){
        int temp = arr[index1];
        arr[index1]= arr[index2];
        arr[index2]=temp;

    return temp;
}

}
