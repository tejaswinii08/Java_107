import java.util.Scanner;
public class armstrong {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        int original=n;
        int temp=n;
        int count=0;
        int sum=0;
        if( n<0){
            System.out.println(n + " is not an Armstrong number.");
        }else{
            do{
                count++;
                temp=temp/10;
                }while(temp!=0);
                temp=n;
            while(temp!=0){
                int digit=temp%10;
                sum+=Math.pow(digit,count);
                temp=temp/10;
            }
            if(sum==original){
                System.out.println(n + " is an Armstrong number.");
            }else{
                System.out.println(n + " is not an Armstrong number.");
            }
        }
        sc.close();
    }
    
}
