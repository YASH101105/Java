public class Ceilingofnumber {
    public static void main(String[] args) {
        int[] arr = {1,2,4,9,12,16,20};
        int target = 15;
        int ans = CeilingNumber(arr,target);
        System.out.println(ans);

    }
    static int CeilingNumber(int[] arr , int target){
        int start =0;
        int end = arr.length-1;
        while (start<=end) {
            int mid = start + (end - start) / 2;
            if (target<arr[mid]){
                end = mid-1;

            } else if (target>arr[mid]) {
                start = mid+1;

            }
            else {
                return start;
            }

        }
        return -1;

    }


}
