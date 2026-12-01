package d06;

public class LC50 {
    public double myPow(double x, int n) {
        return myPowHelper(x,n);
    }

    public double myPowHelper(double x, long n){

        if(n == 0){
            return 1;
        }
        if(n<0){
            return 1/(myPowHelper(x,-n));
        }
        double half = myPowHelper(x,n/2);
        if(n%2 ==0){
            return half*half;
        }
        else{
            return half*half*x;
        }
    }
}
