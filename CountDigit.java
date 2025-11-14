
import java.util.Scanner;

public class CountDigit {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter number :");
        int num=sc.nextInt();

        int c=0;
        while(num>0){
            int rem=num%10;
            c++;
            num/=10;
        }
        System.out.println(c);

    }
}
