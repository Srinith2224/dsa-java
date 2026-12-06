// Highest / Lowest Frequency Elements codeninjas

//import java.util.*;
//public class Solution {
//    public static int[] getFrequencies(int []v) {
//        Map<Integer,Integer> map = new HashMap<>();
//        for(int num : v){
//            map.put(num, map.getOrDefault(num,0)+1);
//        }
//        int maxCount = map.get(v[0]);
//        int minCount =map.get(v[0]);
//        int max = v[0];
//        int min =v[0];
//        for(int n:v){
//
//            if(maxCount<map.get(n)){
//                maxCount = map.get(n);
//                max = n;
//            }
//            else if(maxCount==map.get(n)){
//                if(max>n){
//                    max = n;
//                }
//
//            }
//
//            if(minCount>map.get(n)){
//                minCount = map.get(n);
//                min = n;
//            }
//            else if(minCount==map.get(n)){
//                if(min>n){
//                    min=n;
//                }
//            }
//
//        }
//        int[] ans = {max,min};
//        return ans;
//
//    }
//}