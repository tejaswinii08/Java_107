import java.util.Scanner;
public class input {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your favorite number:");
        int num=sc.nextInt();

        System.out.println("Enter your favorite color:");
        String color=sc.next();

        System.out.println("Enter your CGPA:");
        double cgpa=sc.nextDouble();

        System.out.println(num);
        System.out.println(color);
        System.out.println(cgpa);

        sc.close();

    }
}
