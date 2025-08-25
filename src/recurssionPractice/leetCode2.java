package recurssionPractice;

import java.util.Arrays;

public class leetCode2 {
    public static void main(String[] args) {
        int [] nums={-4,-1,0,3,10};
        int [] ans=find(nums);
        System.out.println(Arrays.toString(ans));

    }
    static int[] find(int[] nums){


        for(int i=0;i<nums.length;i++){
            nums[i]=nums[i]*nums[i];
        }

        Arrays.sort(nums);
        return nums;
    }
}
