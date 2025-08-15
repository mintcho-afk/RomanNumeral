import java.util.Scanner;
//scanner to recieve input from the user.
/**
 * a program that prompts the user to enter a number within the range of
 * 1 through 10.
 * The program should display the Roman numeral version of that number.
 * If conditions aren't met, it should display an error message.
 * 
 * @author Jack Ramos
 * @version 2/7/2024
 */
public class RomanNumerals
{
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number within the range of 1 through 10: ");
        //prompt the user to insert a # between 1-10
        int num = scanner.nextInt();
        //the code will skip the previous array until the right one is matched.

        scanner.close();

        //conditions vv 
        if (num < 1 || num > 10) {

            System.out.println("Error: Number has to be within the range of 1 through 10, please try again.");
        //error message :)
        } else {

            String[] romanNumerals = {"I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"};

            System.out.println("Roman numeral version of " + num + " is " + romanNumerals[num - 1]);
            //When given the right response,this array will translate it into roman numerals.
        }

    }
}
