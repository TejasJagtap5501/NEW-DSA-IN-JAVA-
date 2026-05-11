public class Recursion {

    // Print the num from n to 1 with the help of recursion
    public static void Print(int n) {
        if (n == 1) {
            System.out.println(n);
            return;
        }
        System.out.print(n + " ");
        Print(n - 1);
    }

    /************************************************************* */
    // Print the num from 1 to n

    public static void Print1(int n) {
        if (n == 1) {
            System.out.print(n + " ");
            return;
        }
        Print1(n - 1);
        System.out.print(n + " ");

    }

    /********************************************************** */

    // Factorial of a number
    public static int Fact(int num) {
        if (num == 0) { // if num==0 then it return 1 and send the value =1 to the below function
            return 1;
        }
        int Fact_munus_num = Fact(num - 1); // Store all value in the stack and stre Fact_munus_num = 1 after anouther
                                            // result store
        int F = num * Fact(num - 1); // Multiply 5 * 4 = 20 and return result to below fact
        return F;

    }

    /****************************************************************** */

    // Sum of first n natural number

    public static int Sum(int num) {
        if (num == 1) {
            return 1;
        }
        int Natural = Sum(num - 1);
        int S = Natural + num;
        return S;
    }

    /************************************************************* */
    // Find the fibonaci number of nth index
    // Note: When 2 function recursively call then Tree is created

    public static int Fib(int num) {
        if (num == 0 || num == 1) { // if value = 0 or 1 then it return own value
            return num; // return the value to below stack
        }
        int fib1 = Fib(num - 1);
        int fib2 = Fib(num - 2);
        int Ans = fib1 + fib2;
        return Ans;
    }

    /************************************************************** */

    // Check the given array is sorted or not

    public static boolean isSorted(int arr[], int i) {
        if (i == arr.length - 1) // Base Case ( first all value insert in the stack if arr is sorted then it
                                 // return true)
        {
            return true;
        }
        if (arr[i] > arr[i + 1]) // Execute when arr is not sorted ( give false value to the main function )
        {
            return false;
        }
        return isSorted(arr, i + 1); // if i and i+1 is sorted then check for next 2 element
    }

    /************************************************************************************ */

    // Find the first occurence of element in the array

    public static int first(int arr[], int i, int num) {
        if (i == arr.length) {
            return -1;
        }

        if (arr[i] == num) {
            return i;
        }

        return first(arr, i + 1, num);

    }

    /************************************************************************************ */

    // Find the last occurence of element in the array

    public static int last(int arr[], int i, int key) {
        if (i == -1) {
            return -1;
        }
        if (arr[i] == key) {
            return i;
        }

        return last(arr, i - 1, key);

    }

    /************************************************************************************ */

    // Find the value of X^n with the help of recursion
    // Note : TC = O(n) not too good

    public static int Power(int X, int n) {
        if (n == 0) {
            return 1;
        }
        int pow = Power(X, n - 1);
        int res = X * pow;
        return res;
    }

    /************************************************************************************ */

    // Find the value of X^n with the help of recursion with betten time complexity
    // O(log n)

    // EX: X=2; & n=10
    public static int Power2(int X, int n) {
        if (n == 0) {
            return 1;
        }
        int pow = Power2(X, n / 2); // find the value of n/2 which is 2^5 ( note : we can multiply like Power(X, n/2
                                    // * Power(X, n/2 ) but TC=O(n)
        int pow_square = pow * pow; // divide the 2^10 into 2^5 * 2^5
        if (n % 2 != 0) { // In case of odd n like ( find 2^5 = 2* 2^2* 2^2)
            pow_square = X * pow_square;
        }
        return pow_square;
    }

    /*********************************************************************************** */

    // Q : Tiling Problem you give 2 * n ( n is the input value its a area ) the
    // size of pharshi is 2 * 1 ( 2=height and 1 is width)
    // if n = 3 so in 2 * 3 area how many way to fit the pharshi

    public static int tilling(int n) {
        if (n == 0 || n == 1) { // n = 0 → empty floor → 1 way (do nothing)
                                // n = 1 → only 1 vertical tile → 1 way
            return 1;
        }
        // vertical
        int fnm1 = tilling(n - 1);
        int fnm2 = tilling(n - 2);
        int ans = fnm1 + fnm2;
        return ans;
    }

    /************************************************************************************ */

    // Q: Remove the duplicates character of the String

    // Note: when we pass the value inside the parenthesis for arr or StringBuilder
    // declaration left part in parenthesis and right part in the function calling
    // Note2 : IN boolean arr all value is false

    public static void removeDuplicates(String s, int idx, StringBuilder sb, boolean arr[]) {
        if (idx == s.length()) { // we check full string when idx is at cross the last element
            System.out.println(sb); // when idx is at last we pritn the new substring
            return;
        }

        char currentChar = s.charAt(idx); // String first char
        if (arr[currentChar - 'a'] == true) { // if first value is exit the value is true
            removeDuplicates(s, idx + 1, sb, arr); // if value is exit in the arr we are not insert in SB and increase
                                                   // teh idx value by 1

        } else {
            arr[currentChar - 'a'] = true; // if char is not in SB then we make this place true and add the char in SB
            removeDuplicates(s, idx + 1, sb.append(currentChar), arr); // add the char in sb and increase the index
        }

    }

    /************************************************************** */

    // Friends pairing Problem
    // Q : N is given and we can calculate the number of ways to make pair of
    // friends the pair can be single or double

    public static int pair(int n) {
        if (n == 1 || n == 2) {
            return n;
        }
        // Single
        int fm1 = pair(n - 1); // after 1 pair single how many option is remaining
        // Pair Eg a ,b ,c ,d
        int fm2 = pair(n - 2); // fm2= after remove 1 pair how many people is remain (Eg : 2 people is remian)
        int pair = (n - 1) * fm2; // (n-1) = how many option is there for make a pair ( for 1 people 3 people is
                                  // option)
                                  // pair = means how many pair can be make in 4 people in Eg : 6 pair in 4 people
        // result
        int res = fm1 + pair;
        return res;

    }

    public static void main(String args[]) {
        // Print(10);
        // Print1(10);
        // System.out.print(Fact(5));
        // System.out.print(Sum(10));
        // System.out.print(Fib(9));
        // int arr[] = { 1, 2, 3, 7, 3, 4, 5 };
        // System.out.print(isSorted(arr, 0));
        // System.out.print(first(arr, 0, 55));
        // System.out.print(last(arr, arr.length - 1, 3));
        // System.out.print(Power2(2, 10));
        // System.out.print(tilling(4));

        /************** */
        // Remove the duplicates value
        String s = "teejaas";
        // removeDuplicates(s, 0, new StringBuilder(""), new boolean[26]);

        /************************************** */
        // Friends Pairing
        System.out.println(pair(3));

    }
}
