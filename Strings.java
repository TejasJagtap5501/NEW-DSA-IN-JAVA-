import java.util.*;

public class Strings {

    // Creation of Stirng :

    // Note: Stirng is immutable ( We can not change the string if chage then create
    // new String)

    public static void Create() {
        String a = "Tejas";
        String b = new String("Jagtap");
        System.out.print(a + " " + b);
    }

    public static void Input(Scanner sc) { // Note when you want input in a fuction Use Scanner sc in the Parenthesis
        System.out.print("Enter the String:");
        String a = sc.next();
        sc.nextLine(); // Note :Never mix next() and nextLine() without an extra nextLine() in between.
        System.out.print("Ebter b Str:");
        String b = sc.nextLine();
        System.out.println("The String is :" + a);
        System.out.print("B Str:" + b);

    }

    /**************************************************************************** */

    // Calculate the length of the String
    public static void Length() {
        String a = "Tejas is good boy";
        System.out.println(a.length());

    }

    /************************************************************************* */

    // Concatination of the string

    public static void Concat() {
        String a = "Tejas ";
        String b = "Jagtap";
        System.out.println(a + " " + b);
    }

    /***************************************************************************** */

    // Finding the specific character in the String

    public static void Character() {
        String a = ("Tejas");
        System.out.println(a.charAt(0));
    }

    /************************************************************************************** */

    // print all the stirng

    public static void print() {
        String a = ("Tejas");
        for (int i = 0; i < a.length(); i++) {
            System.out.print(a.charAt(i));
        }
    }

    /******************************************************************** */

    // Check Palindrome

    // 1. Logic : Check First and last if match then true otherwise false

    public static void Palin() {
        String a = "madam";
        int start = 0;
        int end = a.length() - 1;
        boolean ispalindrome = true;
        while (start < end) {
            if (a.charAt(start) != a.charAt(end)) { // charAt() is a function dont write like charAt[];
                ispalindrome = false;
                break; // Use break otherwise it can be infinite
            }
            start++; // It should be outside the class
            end--;
        }
        if (ispalindrome == true) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not palindrome");
        }
    }

    // /++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

    // 2. Logic 2 : Divide the palindrom in two parts and do this with the help of
    // for loop

    public static boolean Palin2(String a) {
        int n = a.length();
        for (int i = 0; i < n / 2; i++) {
            if (a.charAt(i) != a.charAt(n - 1 - i)) {
                return false;
            }
        }
        return true; // Note : return means go value in the function call
    }

    /**************************************************************** */

    // Q:Give a String and find the shortest distance Logic:
    // 1.Distance formula =in square root( X2 - X1 SQUARE) + ( Y2 - Y1 SQUARE)
    // 2. FACE SIDE = NORTH , BACK SIDE = SOUTH , LEFT =WEST , RIGHT : EAST
    // 3. START ( X=0, Y=0)
    // 4. WHEN N=y++, S=y-- , E=x++ , W=x--
    // 5.Note: 1.No need to use X1 ,Y1, X2, Y2 because X1 and Y1 is 0
    // 2. just calculate the value of x
    // 6. Note: Timecomplexity ( O(n)) because use only one for loop

    public static void Shortest() {
        int x = 0;
        int y = 0;
        String str = "WNEENESENNN";
        int n = str.length();
        for (int i = 0; i < n; i++) {
            if (str.charAt(i) == 'N') {
                y++;
            } else if (str.charAt(i) == 'S') {
                y--;
            } else if (str.charAt(i) == 'E') {
                x++;
            } else {
                x--;
            }
        }

        int X2 = (x * x);
        int Y2 = (y * y);
        float shortDistance = (float) Math.sqrt(X2 + Y2);
        System.out.print(shortDistance);

    }

    /********************************************************************* */

    // Concept : Difference between == and equals in string

    // case 1: ==

    // 1.Compares reference (memory address)
    // 2.Checks whether both variables point to the same object
    // 3. Not check the value in the string

    public static void String_check() {
        String a = "Tejas";
        String b = "Tejas";
        String c = new String("Tejas");
        String d = new String("Tejas");

        if (a == b) {
            System.out.println("Same");
        } else {
            System.out.println("Different");
        }

        if (c == d) {
            System.out.println("Same");
        } else {
            System.out.println("Different");
        }

        if (a == d) {
            System.out.println("Same");
        } else {
            System.out.println("Different");
        }

        /* +++++++++++++++++++++++++++++++++++++++++++++++++ */

        // Case 2 : String_name.equals(String_name)

        if (a.equals(d)) {
            System.out.println("Same");
        } else {
            System.out.println("Different");
        }

        if (c.equals(d)) {
            System.out.println("Same");
        } else {
            System.out.println("Different");
        }

    }

    /******************************************************************************** */

    // Q : For given the set of String Print the largest Strnig
    // Note:1.

    // Create the array for String 2.
    // The largest
    // String decide
    // base of

    // Lexicographic ( Based on A to Z sequence A is small and Z is big)
    // 3. Use Predefine function:
    // a.compareTo ( EX : str1.compareTo(str2)) Note: a & A is different value
    // Output:
    // 1: equal to 0 ( Both str are equal)
    // 2: <0 or negative ( str1 is less than str2)
    // 3: >0 or positive( str1 is greater than str2)

    // b.comparetoIgnoreCase ( EX: str1.comparetoIgnoreCase(str2) Note : a and A is
    // are same)

    // Note: Time complexity O(X * N) here X means letten in the word and N menas
    // the length of the array

    public static void greatestString(String fruits[]) {

        String largest = fruits[0];
        for (int i = 1; i < fruits.length; i++) {
            if (largest.compareTo(fruits[i]) < 0) // Note : compare with 0 ( if index 0 stirng is negative then largest
                                                  // is index 1 onwards like that)
            {
                largest = fruits[i];
            }
        }
        System.out.print("The largest string is :" + largest);

    }

    /*********************************************************************************** */

    // Concept : What are Stirng

    // 1. There are two types of memory
    // a: Heap memory : variable value store
    // b: Stack memory : variable store

    // 2. String Builder : When there are multiple changes in a string by using for
    // loop at that time we are not using Stirng we
    // are using String Builder
    // Note :1. When you return then ( return variable.toString(); )
    // 2. When you print direct print the variable

    // Q : Print the char from a to z using sring Builder
    // Time Complexity

    // O(26) ; Beacause 26 letter is added

    public static void StrBuilder() {
        StringBuilder sc = new StringBuilder(""); // Note: StirngBuilder is use because continue value add
        for (char i = 'a'; i <= 'z'; i++) {
            sc.append(i);
        }
        System.out.print(sc);
    }

    /*************************************************************************** */

    // Topic:
    // 1.toUpperCase ( convert all stirng to upper case )
    // Syntax : str_name.toUpperCase()

    // 2: Character.toUpperCase(charAt(index_value)) ( Use for Convert a specific
    // character )

    // Q : For given string Convert to upperCase first letter remaining Same

    public static void toUpper() {
        String str = "hi, i im tejas";
        StringBuilder sb = new StringBuilder("");
        char first = Character.toUpperCase(str.charAt(0));
        sb.append(first);
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == ' ' && i < str.length()) {
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else {
                sb.append(str.charAt(i));
            }
        }
        System.out.print("The String is : " + sb);

    }

    /******************************************************************** */

    public static void Minimize() {
        String str = "aaabbcccdd";
        String Min = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            Integer count = 0;
            while (i < str.length() && str.charAt(i) == ch) {

                count++;
                i++;
            }
            Min += ch;

            if (count > 1) {
                Min += count;
            }
            i--;
        }
        System.out.print("The minimum string is :" + Min);
    }

    /* ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ */

    public static void Minimize2() {
        String str = "aaabbcccdd";
        StringBuilder min = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int count = 0;

            while (i < str.length() && str.charAt(i) == ch) {
                count++;
                i++;
            }

            min.append(ch);

            if (count > 1) {
                min.append(count);
            }

            i--; // ⭐ VERY IMPORTANT
        }

        System.out.print("The minimum string is: " + min.toString());
    }

    public static void check() {
        String a = "Tejas";
        String b = "Jagtap";
        String c = "Tejas";
        System.out.println(a.equals(b) + " " + a.equals(c));

    }
    // Output:false true

    /********************************************************************************* */

    public static void repla() {
        String a = "Tejas".replace("j", " "); // if space between then print space
        System.out.println(a);

    }

    /****************************************************************************** */
    public static void anagrams() {
        String a = "Tejas";
        String b = "Jagtap";
        String c = "Tejas";
        System.out.println(a.equals(b) + " " + a.equals(c));

    }

    // Count the number of vovelw in a a to z ( a , e , i , o ,u )

    /****************************************************************************** */

    // Find the first unique character from the string

    class Solution {
        public static int firstUniqChar(String s) {

            int freq[] = new int[26]; // create new array of 26 index;( for calculate the char come how many times)
            char ch[] = s.toCharArray();

            for (char c : ch) // for every char in the ch[] array store in a c ( ex char c='l' etc )
            {
                freq[c - 'a']++; // freq[ASCII_value of (l==108 - 97) ++] ( give the index of first char in freq
                                 // array and value increase from 0 to 1 if repeat the value =2)
            }
            for (int i = 0; i < ch.length; i++) {
                if (freq[ch[i] - 'a'] == 1) // Find the Freq value for the String first leeter == 1 ( the char come only
                                            // one time )
                {
                    return i;
                }
            }
            return -1;

        }

        static void main(String args[]) {
            firstUniqChar("leetcode");
        }
    }

    /******************************************************************* */

    // Print the specific value after deciaml in floting vaue ;
    // Ex : 3.14235 only print the 3.14

    public static void deci() {
        // Placeholder in String :Search on google
        float num = 3.14235f; // Write f after floating value
        System.out.printf("Formated number is:%.5f", num);
        System.out.println();
        System.out.println(Math.PI);

        System.out.printf("My name is %s and i am %s", "Tejas", "cool"); // we replace value with the %s

    }

    /********************************************************** */
    // Logic Concept
    public static void logic() {
        int a = 10;
        int b = 10;
        System.out.println(a + b);
        System.out.println('a' + 'b');

        String val = (new Integer(10) + "" + new ArrayList<>());
        // Note:
        // 1:When we use + operator for combine they should be primitive data type or
        // one String should be there
        // 2: The ans is in String

    }

    /********************************************** */
    // Various operation use in a string
    public static void operation() {
        String name = "Tejas Jagtap";
        System.out.println(Arrays.toString(name.toCharArray()));
        System.out.println(name.toUpperCase());
        System.out.println(Arrays.toString(name.split(" ")));

    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Create();
        // Input(sc);
        Length();
        Concat();
        Character();
        print();
        Palin();
        String a = "madamk";
        System.out.println(Palin2(a));
        Shortest();
        String_check();

        String fruits[] = { "apple", "mango", "banana" };
        greatestString(fruits);

        StrBuilder();

        toUpper();

        Minimize();
        check();
        repla();

        deci();
        logic();
        operation();

    }

}

/**************************************************************** */
// New Concept for Solving dsa question

// 1: split() ( suppose the Sentense is given then you can convert it into array
// by seperate words for index)
// Syntax: String arr[]=string_name.split();

/************************************************************* */

// 2: toCharArray() — Short & Revision-Friendly
// s.toCharArray()

// 👉 Converts a String into a character array

// 🔸 Example
// String s = "abc";
// char[] arr = s.toCharArray();

/********************************************************** */

// What is String.valueOf()?

// 👉 String.valueOf() converts any data type into a String.

// It is a static method of the String class.

// 🔹 Syntax

// String.valueOf(value);

// EG:
// int num = 123;
// String str = String.valueOf(num);
// System.out.println(str);int num = 123;
// String str = String.valueOf(num);
// System.out.println(str);
