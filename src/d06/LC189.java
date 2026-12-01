package d06;

public class LC189 {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;

        if(k == 0){
            return;
        }
        rotateHelper(nums, 0,(n-k)-1);
        rotateHelper(nums, n-k, n-1);
        rotateHelper(nums, 0, n-1);

    }
    public void rotateHelper(int[] nums, int left, int right){
        while(left<right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
        return;

    }
}
