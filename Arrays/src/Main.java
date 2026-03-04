import java.util.Scanner;
import java.util.*;
class main {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int[] nums = new int[5];
     for(int i = 0; i<nums.length;i++){
         nums[i] = sc.nextInt();
     }
        System.out.println(Arrays.toString(nums));
}
}

