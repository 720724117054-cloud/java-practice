
import java.util.Scanner;

class OctalToHex
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an octal number: ");
        String octal = sc.next();

        String binary = "";

    
        for(int i = 0; i < octal.length(); i++)
        {
            int digit = octal.charAt(i) - '0';

            String[] bin = {"000", "001", "010", "011",
                            "100", "101", "110", "111"};

            binary = binary + bin[digit];
        }

    
        int decimal = Integer.parseInt(binary, 2);
        String hex = Integer.toHexString(decimal).toUpperCase();

        System.out.println("Binary: " + binary);
        System.out.println("Hexadecimal: " + hex);
    }
}
