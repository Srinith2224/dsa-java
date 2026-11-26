package basic_maths;

import java.util.Scanner;

public class ReverseInteger {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        ReverseInteger r = new ReverseInteger();
        int ans = r.reverseInt(a);
        System.out.println(ans);

    }
    public int reverseInt(int x){
        long temp = 0;
        if(x>0){
            temp = x;
        }
        if(x<0){
            temp = -(long)x;
        }
        long place =1;
        while(temp>=10){
            temp = temp/10;
            place = place*10;
        }
        long result =0;
        while(x!=0){
            int digit = x%10;
            result = digit*place + result;
            x = x/10;
            place = place/10;
        }
        if(result>Integer.MAX_VALUE){
            return 0;
        }
        if(result<Integer.MIN_VALUE){
            return 0;
        }

        return (int)result;
    }
}
