import java.util.Scanner;
public class calculatormethod {
    
    static void add(int a, int b){
        int sum = a + b;
        System.out.println("SUM : " + sum);
    }
    static void sub(int a, int b){
        int sub = a - b;
        System.out.println("DIFFERENCE : " + sub);
    }
    static void mul(int a, int b){
        int mul = a * b;
        System.out.println("PRODUCT : " + mul);
    }
    static void div(int a, int b){
        if(a == 0 || b == 0){
            System.out.println("Don't enter 0");
        }
        else{
            int div = a/b;
            System.out.println("QUOTIENT :" + div);
        }
    }
    static void mod(int a, int b){
        if(a == 0 || b == 0){
            System.out.println("Don't enter 0" );
        }
        else{
            int mod = a%b;
            System.out.println("REMAINDER :" + mod);
        }
    }
    static void power(int a, int b){
        int power = (int) Math.pow(a,b);
        System.out.println("POWER : " + power);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int a = sc.nextInt();
        System.out.print("Enter second number : ");
        int b = sc.nextInt();
        System.out.print("Enter operation : ");
        String operation = sc.next();
        switch (operation) {
            case "+":
                add(a,b);
                break;
            case "-":
                sub(a,b);
                break;
            case "*":
                mul(a,b);
                break;
            case "/":
                div(a,b);
                break;
            case "%":
                mod(a,b);
                break;
            case "^":
                power(a,b);
                break;
            default:
                System.out.print("Invalid operation");
        }
        sc.close();
    }
}
