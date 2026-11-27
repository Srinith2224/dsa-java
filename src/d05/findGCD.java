package d05;

public class findGCD {
    public int getGCD(int[] nums) {
        int smallestNumber = nums[0];
        int largestNumber= nums[0];
        for (int num : nums) {
            if (smallestNumber > num) {
                smallestNumber = num;
            }
            if(largestNumber<num){
                largestNumber = num;
            }
        }

        for(int i=smallestNumber;i>=1;i--){
            if(smallestNumber % i ==0 && largestNumber% i ==0){
                return i;
            }
        }
        return 1;
    }

    public static void main(String[] args){
        findGCD sol = new findGCD();
        System.out.println(sol.getGCD(new int[] {9,8,6}));
    }
}
