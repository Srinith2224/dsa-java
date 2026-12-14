//package d08;
//268. Missing Number
//public class MissingNumber {
//    class Solution {
//        public int missingNumber(int[] nums) {
//            int x=0;
//            for(int i=0;i<=nums.length;i++){
//                x = x ^ i;
//            }
//            for(int v :nums){
//                x = x ^ v;
//            }
//
//            return x;
//
//        }
//    }
//
//    class Solution {
//        public int missingNumber(int[] nums) {
//
//
//            long sum1 = (long)nums.length*(nums.length +1)/2;
//
//            long sum2=0;
//            for(int i:nums){
//                sum2 = sum2 +i;
//            }
//
//            long n = sum1-sum2;
//            return (int)n;
//
//        }
//    }
//
//    class Solution {
//        public int missingNumber(int[] nums) {
//
//            boolean[] seen = new boolean[nums.length+1];
//            for(int v:nums){
//                seen[v]=true;
//            }
//            for(int i=0;i<=nums.length;i++){
//                if(seen[i] ==false){
//                    return i;
//                }
//            }
//            return -1;
//
//        }
//    }
//    class Solution {
//        public int missingNumber(int[] nums) {
//
//            int n=0;
//            for(int i=0;i<=nums.length;i++){
//                boolean notfound=true;
//                for(int j=0;j<nums.length;j++){
//                    if(i == nums[j]){
//                        notfound = false;
//                        break;
//                    }
//                }
//                if(notfound == true){
//                    n = i;
//                    break;
//                }
//
//            }
//            return n;
//
//        }
//    }
//}
