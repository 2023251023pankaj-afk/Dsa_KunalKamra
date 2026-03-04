import java.util.Arrays;

class Solution {
    int[] nums = {0,1,2,3,4};
    int[] index = {0,1,2,2,1};

    public int[] createTargetArray(int[] nums, int[] index) {
        int[] target= new int[nums.length];
        for(int i = 0; i<nums.length;i++){
            target[index[i]] = nums[i];
        }
        return target;
    }
}

