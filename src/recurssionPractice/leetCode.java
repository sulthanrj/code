package recurssionPractice;

public class leetCode {
    public static void main(String[] args) {
        int[] nums={0,0};
        System.out.println(find(nums));

    }
    static int find(int [] nums){
        int count=0;
        int leftSum=0;

        for (int i = 0; i <=nums.length-2; i++) {
            leftSum+=nums[i];
            int rightSum=0;
            for (int j = i+1; j <=nums.length-1 ; j++) {
                rightSum+=nums[j];


            }
            if(leftSum>rightSum){
                count++;
            }

        }
        return count;
    }
}
