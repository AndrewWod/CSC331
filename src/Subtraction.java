/*******************************************************
 * Andrew Woodard
 * 09/01/2025
 * First Project of CSC331 - computing select binary representations of numbers and subtracting using Two's Complement
 * Task 1 and Task 2 are completed within the code, see below for tasks 3 and 4
 *******************************************************/

/*******************************************************
 * Task 3:  In your own words, explain how the CPU uses logic circuits to arrive at the result.
 *
 * The cpu uses the twos complement method which makes the cpu treat the most significant bit as negative, and all others as positive.  For example,
 * in 4 bits, 0111 = (0*(-8)) + (1*4) + (1*2) + (1*1) = 0+4+2+1 = 7, and 1011 = (1*(-8)) + (0*4) + (1*2) + (1*1) = (-8)+0+2+1 = -5.  With this,
 * instead of seeing A - B as "A minus B", on the cpu level, it views this operation as A plus negative B, or A + (-B).  This allows for the cpu to
 * use simple logic gates to create an add function, to compute both additions and subtractions.  The add function is created with the logic gate:
 * A XOR B XOR carryIn to arrive at the sum value, and [(A AND B) OR (A AND carryIn) OR (B AND CarryIn)] to arrive at the carryOut value, which becomes
 * the carryIn value for the next bit.  So, by allowing the first bit to represent a negative number for the cpu, subtraction can become addition.
 *
 *******************************************************/

/*******************************************************
 * Task 4:  Why do you think computers use binary arithmetic instead of decimal? Write at least five sentences.
 *
 * Computers use binary arithmetic because it is the simplest and most efficient way for transistors to operate.  With just two modes, on and off,
 * data is able to be stored more effectively on the hardware underlying the computer.  If more states were introduced, there would be more room
 * for error as the computer would have to differentiate multiple electrical signals, which in reality each have a range.  Adding more states allows
 * for my opportunities for a bits electrical signal to flow into a different range than it is supposed to, or be misinterpreted by the reader.  The binary
 * system also coincides much easier with logical arithmetic, allowing the computer to do both.  Overall, as hardware has continued to get smaller, the
 * binary system has been the most effective way at ensuring a computers ability to execute processes and store data reliably over the long term.
 *
 *******************************************************/

import java.util.*;
public class Subtraction {
    public static void main(String[] args){

        /**********************************************
         Task 1
         **********************************************/

        //prints statement and calls a function to get each number's binary representation
        System.out.println("Task 1: The numbers 5, 3, and 2 in binary are:");
        boolean[] five = intToBinary(5);
        boolean[] three = intToBinary(3);
        boolean[] two = intToBinary(2);

        //prints 5's binary representation
        for (int i = 0; i < 32; i++) {
            if (five[i])
                System.out.print(1);
            else
                System.out.print(0);
        }
        System.out.println("");

        //prints 3's binary representation
        for (int i = 0; i < 32; i++) {
            if (three[i])
                System.out.print(1);
            else
                System.out.print(0);
        }
        System.out.println("");

        //prints 2's binary representation
        for (int i = 0; i < 32; i++) {
            if (two[i])
                System.out.print(1);
            else
                System.out.print(0);
        }
        System.out.println("");

        /**********************************************
         Task 2
         **********************************************/

        //prompts user and receives integer inputs to compute
        Scanner scanner = new Scanner(System.in);
        System.out.println("Task 2:  I return A - B for integers where A > B.  To start, please enter a value for A:");
        int a = scanner.nextInt();
        System.out.println("Now enter the value for B:");
        int b = scanner.nextInt();

        //calls function to get the binary representation of the numbers
        boolean[] aBinary = intToBinary(a);
        boolean[] bBinary = intToBinary(b);

        //prints int a in binary
        System.out.print("A in binary is ");
        for (int i = 0; i < 32; i++){
            if(aBinary[i])
                System.out.print(1);
            else
                System.out.print(0);
        }
        System.out.println("");

        //prints int b in binary
        System.out.print("B in binary is ");
        for (int i = 0; i < 32; i++){
            if(bBinary[i])
                System.out.print(1);
            else
                System.out.print(0);
        }
        System.out.println("");

        //Calls functions to get the value from the bit operation, and the value in its binary form
        int c = subtract(a,b);
        boolean[] cBinary = intToBinary(c);

        //prints to user the decimal and binary answer to A - B
        System.out.print("The answer is " + c + " in decimal and ");
        for (int i = 0; i < 32; i++) {
            if(cBinary[i])
                System.out.print(1);
            else
                System.out.print(0);
        }
        System.out.println(" in binary!");
    }

    //Converts b into its twos complement form by first applying the NOT operation, then adding 1, then adds this value to a
    //returns the answer to a - b
    public static int subtract(int a, int b){
        return a + (~b+1);
    }

    //receives and int value and returns a boolean array, that contains the int's value in binary
    //false equals 0 and true equal 1
    //returns an array of length 32, since the int datatype is 32 bits
    //array[31] is the 1's bit, array[30] is the 2's bit, etc.
    public static boolean[] intToBinary(int x) {
        boolean[] array = new boolean[32];

        for (int i = 0; i < 32; i++) {
            array[32 - i - 1] = x % 2 == 1;
            x = x / 2;
        }

        return array;
    }
}
