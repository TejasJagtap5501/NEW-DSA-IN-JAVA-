import Searching.Binary;

public class Bit_Manupilation {

    // LSB (Least Significant Bit) : Last Right side bit
    // MSB ( Most Signifiacant Bit): Left Side first bit

    public static void Add() {
        System.out.println(5 & 6); // Binary AND
        /******************** */
        System.out.println(5 | 6); // Binary OR
        /*********************************** */
        System.out.println(5 ^ 6); // Binary XOR (same input = 0 and different input = 1 )( if and only if or
                                   // exclusive or )
        // Note: ( XOR = if you XOR any number with 1 )
        // 1:if the number is even its become the odd EX : 2 XOR 1 => 3 (one add in even
        // number )
        // 2:if the number is odd its become the even Ex : 3 XOR 1 => 2 ( one minus in
        // odd number )
        /********************************************* */
        System.out.println(5 << 2); // Binary Left Shift Operator ( formula : a * 2^b) a=5 and b=2
        // Ex: 1010 <<1 then its become 10100 ( one more zero add to its right side )
        /***************************************** */
        System.out.println(6 >> 1); // Binary Right Shift Operator ( formula : a / 2^b) a=6 and b=1
        // Ex: 0011001 >> 1 then its become 001100
        /**************************************** */
        // Compliment ( ~ )
        // Ex 10011 => 01100 ( change the binary 0 to 1 and 1 to 0)
    }

    /****************************************** */

    // Q: check number is even or odd
    // Note: YOu know before solve this question
    // 1: in any binary first right side number is 2^0 =1 which is odd and other
    // remaining is even number
    // 2: if that 1st number is 1 then its odd if its 0 then the number is even
    // 3:if we & num with 1 we get that right side first number and reamaning part (
    // right side ) get zero ( the number remain either 1 or zero )
    public static void oddEven(int n) {

        int bitmask = 1; // we perform Binary And with 1 (we want starting value 0 and only right side
                         // bit as it is )
        if ((n & bitmask) == 0) { // 0: even AND 1:odd
            System.out.println("Even Number");
        } else {
            System.out.println("Odd number");
        }
    }

    /************************************************ */
    // Get bit ( find the index 0f i bit ( its a 0 or 1 ))
    // Note: the index is start from 0 ;
    // Logic: find the 2nd index of 6
    // a:Take 6 as it is ( 0110)
    // b:We know that if we & any number with one we get the same number where
    // binary ( 0001) 1 is present
    // Ex: 0110 & 0001 => result= 0
    // c: We have to move that binary 1 in at that position where that index is
    // present
    // d: if the 1 come at that posion we get that index value bez when in binary
    // (1) is move so left and right part is zero
    // e: EX: find 2 idx of 6 binary
    // 6 : 0110
    // 1<<2: 0100 perform & operation we get the index value which is 1 presetn at
    // index 2

    public static int num(int num, int i) {
        int bitmask = 1 << i; // first we are at right side (0001) value we move to ith value ( bitmast 1
                              // means
                              // (1<<0 ))
                              // a=1 and b=0 ( formula ) 1 * 2^b = 1
        if ((num & bitmask) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    /************************************************ */
    // Set bit from 0 to 1
    // Note:
    // 1:& give as it is number
    // 2:if we perform any number and binary one with | (or ) we change the bit from
    // 0 to 1 of that number where 1 is present in the binary 1
    // Ex: Change the 0 th idx of 6 to 1 .
    // 0110 | 1<<0 (i) means add i zero to right side => 0111 or 0110 | 0001 =>0111
    public static int Set(int num, int i) {
        int bitmask = 1 << i; // first we are at right side 1(0001) value we move to ith value ( bitmast 1
                              // means
                              // (1<<0 ))
                              // a=1 and b=0 ( formula ) 1 * 2^b = 1
        return num | bitmask;

    }

    // Set bit from 1 to 0

    public static int Clear(int num, int i) { // in number 10 (1010 and i=1)
        int bitmask = ~(1 << i); // at index 1 the value is 1 and other index value is zero but we want to make
                                 // index 1 ( 1 -> 0)
                                 // we calulate the 1's Complement of left shift
                                 // a=1 and b=index_value ( formula ) 1 * 2^b = 1
        return num & bitmask; // Perform the and operator between number and bitmask

    }

    /******************************************************************************************** */
    // Q : input number and i ( if i==2 then in number left side 2 value is become 0
    // )
    // Ex : number 15 : 1 1 1 1
    // output : 1 1 0 0
    // i==2 the left side 2 value become zero

    public static int clearBits(int num, int i) {
        int bitmask = (~0) << i;
        return num & bitmask;
    }

    /****************************************************** */
    // Q: the number is given find its a belong to 2^n
    // Ex: 4 = 2^2
    // 8 = 2^3
    // Note: if you use logic AND gate between number and number-1 then you get zero

    public static void find(int num) {
        if ((num & num - 1) == 0) { // And gate with only num -1 not use with num +1
            System.out.print("Yes");
        } else {
            System.out.print("No");
        }
    }

    // ***************************************************************** */
    // Q : Count the number of 1 in the binary number

    public static void count(int num) {
        int count = 0;
        while (num != 0) {
            int bitmask = 1 << 0;
            if ((num & bitmask) == 1) {
                count++;
            }
            num = num >> 1;
        }
        System.out.println(count);

    }

    /*************************************************************** */
    // Q : Given an array there is one elemnt which is present at one time and other
    // element is present and twice find that 1 element
    // Logic : in array like [2,3,4,-2,1,-3,-4] ans => 1 ( plus and minus is cancel
    // )
    // 2: Just like that if we XOR every element with other we same element get
    // cancel and remain that single element ( order does not matter
    // )

    public static int XOR(int arr[]) {
        int unique = 0; // initial value
        for (int num : arr) {
            unique ^= num;
        }
        return unique;
    }

    /************************************************* */
    // Write a magic number for the nth number
    // if number =6 ( 0110) and base=5
    // magic number = 0*5^1 + 1*5^2 + 1*5^3 + 0*5^4 = 150 This is the magic number
    // Logic:
    // 1:Take a LSB and perform & with 1 = give you last first value of binary (
    // start from right )
    // 2:Remove the first MSB ( num>>1)

    public static void Magic(int num) {
        int n = num; // take number value
        int ans = 0;
        int base = 5;
        int count = 0;
        while (num > 0) { // nutil number is present
            int first = num & 1; // take the last number
            num = num >> 1; // remove the first number
            ans += first * base; // ans=0+0*5=0;
            base = base * 5; // first numbr base is 5 for second base =25 for third base=125 etc ;
            count++;
        }
        System.out.println("The mangic number for " + n + ":" + ans);
        System.out.println(count);
    }

    /************************************************************** */
    // Find the how many number is present in the decimal or binary number
    // (6)b=10 => 1number
    // (6)b=2 => 3 number how to find how many number is present

    // Logic We can use counter or there is 1 formula
    public static void Count(int num) {
        int count = 0;
        while (num > 0) {
            count++;
            num = num >> 1;
        }
        System.out.println("The number is preset at:" + count);
    }

    public static void Count2() { // TC = log n ( )
        int num = 101002;
        int b = 10;
        int ans = (int) (Math.log(num) / Math.log(b)) + 1;
        System.out.println("The number is preset at:" + ans);
    }

    /******************************************************************* */
    // Check the binary number is power of 2 or not
    // Ex: 1000000 = yes , 100000100 = No because the one is only present at MSB (
    // Except MSB 1 is present then its not power of 2 )
    // Logic :
    // if we Perform and in between that Number and Number-1 then two cases:
    // 1:ans is zero => yes power of 2
    // 2:ans is not zero => No power of 2

    public static void powerOf2(int num) {

        if ((num & num - 1) == 0) {
            System.out.print("YES power of 2");
        } else {
            System.out.println("No power of 2 ");
        }
    }

    /**************************************************** */
    // Question : find the 3^6 value base=3 and power=6
    // Logic:
    // 1: consider 3^110 ( consider in binary )
    // 2:take a first (0) digit from power two case:
    // if its 0:remove it and make square of base
    // it its 1: add base in the ans
    // 3:continue until the power is greate than 0

    public static int Power() {
        int ans = 1;
        int base = 3;
        int power = 6;
        while (power > 0) { // until power is greate than 0
            if ((power & 1) == 1) { // check the firts value of the ans
                ans = ans * base; // if satisfy then ans multiply by base
            }

            base *= base; // Every time we double the base
            power = power >> 1; // Remove the first value from power
        }
        return ans;
    }

    public static void Decimal_to_Binary() {
        int num = 4;
        System.out.println(Integer.toBinaryString(num)); // which convert the decimal to binary
    }

    public static void Binary_to_Decimal() {
        int ans = 0;
        int base = 1;
        int binary = 0b1001; // use 0b for compiler understand this is binary not decimal number
        while (binary > 0) {
            if ((binary & 1) == 1) {
                ans += base * 1;
            }
            base += base;
            binary = binary >> 1;
        }
        System.out.println(ans);
    }

    /***************************************************** */
    // Question: Count the number of zero present in the binary
    // Logic :
    // 1:if we perform & with num and num-1 then the right side first one in binary
    // become a zero
    // 2:we perform until all one are not zero and increase count

    public static void Count_one_in_Binary() {
        int num = 45;
        System.out.println(Integer.toBinaryString(num));
        int count = 0;
        while (num > 0) {
            count++;
            num = (num & (num - 1));
        }
        System.out.println("The total number of 1 is :" + count);
    }

    /******************************************************************************** */
    // Question: Find the XOR between 0 to a
    // Ex: find XOR from 0 to 9
    // 0 -> 0
    // 1 -> 1
    // 2 -> 3
    // 3 -> 0
    // 4 -> 4
    // 5 -> 1
    // 6 -> 7
    // 7 -> 0
    // 8 -> 8
    // 9 -> 1 this mean 0^1^2^3^4^5^6^7^8^9 = 1
    // Logic :
    // We can see from the observation

    // 1:Every forth number is 0
    // 2:if we perform ( a%4=0) the ans is ( a )
    // 3: if (a%4=1) => ans= 1
    // 4: if ( a%4=2) => ans=a+1
    // 5:if( a%4=3) => ans= 0
    // Code : use if else to solve the question
    public static int Range(int x, int y) // x is starting and y is lst number
    {
        int ans = 0;
        while (x <= y) {
            if (x % 4 == 0) {
                ans = x;
            } else if (x % 4 == 1) {
                ans = 1;
            } else if (x % 4 == 2) {
                ans = x + 1;
            } else if (x % 4 == 3) {
                ans = 0;
            }
            x++;
        }
        return ans;

    }

    /****************************************************************************** */
    // Question: if the range like 3 to 9 something ( which is not start form zero)
    public static void Range2(int a, int b) // a is starting and b is lst number
    {

        int zero_to_nine = Range(0, 9);
        int zero_to_a_minus_1 = Range(0, a - 1);
        int ans = (zero_to_nine ^ zero_to_a_minus_1);
        System.out.println(ans);

        /* ++++++++++++++++++++++++++++++++++++++++++++++++ */
        // We can perform this using for loop
        int ans2 = 0;
        for (int i = a; i <= b; i++) {
            ans2 ^= i;
        }
        System.out.println(ans2);

    }

    /******************************************************************************** */
    /********************************************************************************* */
    public static void main(String args[]) {
        // Add();
        // oddEven(5);
        // System.out.println(num(10, 2));
        // System.out.println(Set(10, 2));
        // System.out.println(Clear(10, 1));
        // System.out.println(clearBits(15, 2));
        // find(4);
        // count(15);
        /**************************** */
        // int arr[] = { 2, 3, 4, 1, 2, 1, 3, 6, 4 };
        // System.out.println(XOR(arr));

        /********************************** */
        // Magic(6);
        // Count2();
        // powerOf2(16);

        /******************************* */
        // System.out.println(Power());
        // Decimal_to_Binary();
        // Binary_to_Decimal();
        // Count_one_in_Binary();
        // System.out.print(Range(0, 6));
        Range2(3, 9);

    }
}
/**************************************************
 * NOTES
 *******************************************/

// Number System
// 1:Decimal Number System : 0 to 9 ( Base =10 ) means there are 10 number you
// can use

// 2:Binary Number : 0 and 1 ( Base =2)
// Ex: 10 => 1010 with base 2

// 3:Octal : 0 to 7 number
// Note: its not contain the 8 and 9

// 4:HexaDecimal(16 number) : 0 to 9 , A , B,C,D,E,F
// Ex: (10)base=10 = (A) base 16

/*********************************************************************** */
// # Conversion

// 1 : Decimal to base b ( b=any base which is 2 or ,8 , 16 )

// Ex: (17)base=10 to (binary)base=2 here b=2
// Steps : Keep dividing by base and take remainder ( remainder = remeaning part
// ) take in below to upper
// a: 17 /2 so remainder = 1
// b: 8 /2 so r=0
// c: 4/2 so r=0
// d: 2/2 so r=0
// d r=1
// Ans = 10001 (Buttom to up )

// Example 2 :
// convert (17) base=10 to (?)base=8

// step 1: 17 /8 remainder=1
// Ans : (21)base 8
// like 8|17
// 2 => 1
// ---
// Explanation => 8 2ja 16 remainder 1

/******************************************************* */
// Conver base to decimal
// Ex: 17 binary is ( 10001 )
// We can convert into decimal Like ( 1* 2^4 + 1* 2^3 + 1* 2^2 + 1* 2^1 + 1*
// 2^0) => ( 17 ) base=10

// Question : how you convert the base=2 to base=8
// Ans : Convert that base to decimal and then convert that decimal to base 8

/************************************************************************** */
// #Negative of a number

// 1 byte=8 bit
// suppose : 10 => 00001010
// LSB = 0
// MSB = 0 :Which tell us the value is negative or positive ( 0:Positive and
// 1:Negative )

// EX: convert +10 to -10 in binary
// find the 2s complement of 10 in 8 bit

/**************************************************************   */

// Range formula = -2^n-1 to 2^n-1 -1
// n=bits

/*************************************************************** */