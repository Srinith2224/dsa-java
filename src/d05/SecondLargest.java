package d05;

public class SecondLargest {
    public static int findSecondLargest(int[] arr) {
        long largest = Long.MIN_VALUE;
        long secondLargest = Long.MIN_VALUE;
        for(int num : arr){
            if(largest < num){
                secondLargest = largest;
                largest = num;
            }
            else if(secondLargest < num && largest> num){
                secondLargest = num;
            }

        }
        if(secondLargest==Long.MIN_VALUE){
            return -1;
        }
        return (int)secondLargest;

    }
    public static void main(String[] args){

        System.out.println(findSecondLargest(new int[] {10,5,10}));
    }
}
