import java.util.Scanner;
public class Sumofnumbers{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int digit;
        int sum=0;
        while(n>0){
            digit=n%10;
            sum=sum+digit;
            n=n/10;
        }
        System.out.print(sum);
    }
}git