

public class BinarySearch {
    public static void main(String[] args) {
        int arr[] = {2,4,56,67,78,90,121};
        int element = 78;
        int ans = binarysearch(arr,element);
        System.out.println(ans);

    }
    // return index if element is found
    // return -1 if element is not found in the array
    static int binarysearch(int [] arr, int element ){
        int str = 0;
        int end = arr.length -1;
        while (str<=end){
            //find the middle element in the array
//            int mid = (str + end )/2;
            int mid = str + (end - str )/2;
            if (element>arr[mid]){
                str = mid+1;
            } else if (element<arr[mid]) {
                end = mid-1;

            }
            else {
                return mid;
            }
        }
        return -1;

    }
}
