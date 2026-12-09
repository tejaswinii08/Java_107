import java.util.Scanner;
public class evenorodd2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        String result=(n%2==0) ? "Even" : "Odd";
        System.out.println(result);
        sc.close();
    }
}
