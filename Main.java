
import java.util.Scanner;

class Main {
    public static double solve(double guess, double x) {
        //Until the estimated value of the variable reaches the selected precision, the process will be repeated 
        if (Math.abs(guess-x/guess)<=0.001) {
            return guess;
        } else {
            double x1;
            if (guess==0) {
                x1=x;
            }
            else {
                x1=x/guess;
            }
            return solve((x1+guess)/2, x);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x = sc.nextDouble();
        sc.close();
        System.out.printf("%.2f", solve(0, x));
    }

}
