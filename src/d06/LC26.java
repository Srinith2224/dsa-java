package d06;

public class LC26 {
    public int removeDuplicates(int[] nums) {
        int k = 1;
        int d = nums[0];
        for(int i=1;i<nums.length ; i++){
            if(d == nums[i]){
                continue;
            }
            else{
                d = nums[i];
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
}
