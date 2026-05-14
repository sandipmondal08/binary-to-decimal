import java.util.*;
public class binaryToDecimal {
    public static void binToDec(int binary){
        int num = binary;
        int pow = 0;
        int decimal = 0;
        while(binary > 0){
            int lastDigit = binary % 10;
            decimal = decimal + (lastDigit * (int)Math.pow(2,pow));
            pow++;
            binary /= 10;
        }
        System.out.print("Decimal of "+num+" is "+decimal);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        int a = sc.nextInt();
        binToDec(a);
    }
}
