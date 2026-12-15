import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Factorial obj = new Factorial();
        System.out.println("enter the numbers n and r");
        Scanner sc = new Scanner(System.in);
        int inputNum1= sc.nextInt();
        int inputNum2= sc.nextInt();

        double ans = obj.nCr(inputNum1,inputNum2);
        System.out.println("Factorial is : "+ ans);
    }
    int facto(int num){
        int fact=1;
        for(int i=1;i<=num;i++){
            fact*=i;
        }
        return fact;
    }
    double nCr(int n , int r){
        Factorial obj = new Factorial();
        int nano = obj.facto(n);
        int remo = obj.facto(r);
        int naro = obj.facto(n-r);   
        double ans = nano/(remo*naro) ;
        return ans;
        
    }
}
