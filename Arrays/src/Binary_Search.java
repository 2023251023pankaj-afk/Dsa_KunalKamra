public class Binary_Search {
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 9, 14, 16, 17, 18};
        int target = 15;
        int ans =findCealing(arr, target);
        System.out.println(arr[ans]);
    }
    static int findCealing( int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
           int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] > target) {
                end = mid-1;
            } else {
                start = mid + 1;
            }
        }
        return start; // CEALING OF THE NUMBER
      //  return end; // FLOOR OF THE NUMBR
    }
}

