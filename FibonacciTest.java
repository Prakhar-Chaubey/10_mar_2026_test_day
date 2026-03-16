import java.util.Scanner;

class FibonacciTest{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = 0;
        int b = 1;
        int c;
        System.out.println("Enter the range :");
        int n = sc.nextInt();
        System.out.println("----------FIBONACCI SERIES UPTO "+n+" TERMS----------");
        System.out.print(a+" , ");
        System.out.print(b+" ");

        for(int i = 2; i < n; i++)
        {
            c=a+b;
            System.out.print(", " +c+" ");
            a=b;
            b=c;
        }
             
             
    }
}