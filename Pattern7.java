import java.util.*;
public class Pattern7 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // int x=sc.nextInt();
        // int y=sc.nextInt();
        // int c=0;
        // while(n-->0){
        //     int l=sc.nextInt();
        //     int r=sc.nextInt();
        //     for(int i=l;i<=r;i++){
        //         if(i>=x&&i<=y){
        //             c++;
        //         }
        //     }
        //     System.out.println(c);
        // }






        int n=sc.nextInt();
        int c=0;
        int i=1;
        // int t=0;
        while(n>0){
            c=n-i;
            i++;
            // t++;
            n=c;
        }
        System.out.println(i-1);
    }
}
