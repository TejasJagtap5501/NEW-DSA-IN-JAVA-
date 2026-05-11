// What is recursion : The function thay call its self known as recursion 
// Note:
// 1:In recursion if a function call them again and again every function take memory 
// 2:Its help us to convert a bigger problem into smaller problem

// Q:How we know that the problem can be solve by recursion 
// 1: With practice
// 2:If we can solve the smaller version 

package Rucursion;

public class Recursion_Intro {

    public static void main(String[] args) {
        // Recursion(5);
        /************************ */
        // System.out.println(Fibo(6));

        /********************************* */
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8 };
        // System.out.println(BS(arr, 7, 0, arr.length - 1));
        /*********************************************** */
        // System.out.print(Fact(5));
        // System.out.println(Sum_of_N(5));

        /*************************************** */
        // System.out.println(Sum_of_digit2(1342));

        /********************************************* */
        // Reverse_the_number(12345);
        // System.out.print(reverse);
        // System.out.println(Reverse_the_number2(12345));

        /******************************************** */
        // System.out.println(count(1010, 0));

        /************************************** */
        System.out.println(Steps(14));
    }

    /******************************************************************** */
    public static int Fibo(int num) {
        if (num == 0) {
            return 0;
        }
        if (num == 1) {
            return 1;
        }
        // Note:
        // 1:IN tree problem if you written (num-1 ) and after that (num-2 ) then first
        // execute the (num-1) function then (num-2 ) function /
        // 2:When you got the return value then you send this value where they call and
        // then call to the right side for anouther value
        // 3:Until left tree is not finish right tree is not call
        int n_minus_1 = Fibo(num - 1);
        int n_minus_2 = Fibo(num - 2);
        int ans = n_minus_1 + n_minus_2;
        return ans;

    }

    /***************************************************************** */

    public static void Recursion(int num) {
        if (num == 0) {
            return;
        }
        System.out.println(num);
        // This is the tail recursion bez its last function and call anouther function (
        // not perform any addtion or any operation then return a value )
        // Like: i print my value print your value by your own i dont care
        Recursion(num - 1);

    }

    /********************************************************************************/

    public static int BS(int arr[], int target, int s, int e) {
        int mid = s + (e - s) / 2;
        if (s > e) {
            return -1;
        }

        if (target == arr[mid]) {
            return mid;
        }

        if (target > arr[mid]) {
            return BS(arr, target, mid + 1, e);
        } else {
            return BS(arr, target, s, mid - 1);
        }
    }

    /*********************************************************************************** */
    // Logic:
    // 1:to find the 5 Factorial
    // 2:5 says that find 4 Fact then multiply with me ( 5 * 4!)
    // 3:4 says find the 3! then ( 4 * 3! ) like at end (2 * 1!)
    // 4:1! give the ans 1 then the ans is return to where its call
    public static int Fact(int num) {
        if (num == 1) {
            return 1;
        }
        int ans = num * Fact(num - 1);
        return ans;
    }

    /********************************************************************************** */
    // Sum of N number
    public static int Sum_of_N(int num) {
        if (num == 1) {
            return 1;
        }
        return num + Sum_of_N(num - 1);

    }

    /******************************************************************************* */
    // Sum of digit
    // EX:1342 = 1+3+4+2=10
    // Without recursion

    public static int Sum_of_digit(int num) {
        int sum = 0;
        while (num > 0) {
            int last = num % 10;
            sum += last;
            num /= 10;
        }
        return sum;
    }

    public static int Sum_of_digit2(int num) {
        if (num / 10 == 0) {
            return num;
        }
        int sum = num % 10 + Sum_of_digit2(num / 10); // For product change the sign + to *
        return sum;
    }

    /********************************************************************************** */
    // # concept of n-- and n++
    // n--: pass the num then sub stract
    // --n: substract first then --

    public static void Concept(int num) { // Note: we are in infinie loop
        if (num == 0) {
            return;
        }
        System.out.println(num);

        Recursion(num--); // never decrement always pass the num

    }

    /****************************************************************** */
    // Question: Reverse the number
    static int reverse = 0;

    public static void Reverse_the_number(int num) {
        if (num == 0) {
            return;
        }
        reverse = reverse * 10 + num % 10;
        Reverse_the_number(num / 10);
    }

    /* +++++++++++++++++++++++++++++++++++++++++++++++++++++ */
    // Reverse a num : we use a helper function
    // Helper fun = if we need to pass extra argument then we create a new function
    // EXplain: 1 st fun is reverse where we pass num but for next we also want to
    // send the one extra argument so this fun2 is call form func 1
    // logic :
    // num :12345
    // we take right side 1st number ( 5 ) and multiply with 10000 ( 1 * 50000) then
    // call helper function divide by 10 and multiply by 10^3

    public static int Reverse_the_number2(int num) {

        int len = (int) (Math.log10(num)) + 1;
        return helper(num, len);
    }

    public static int helper(int num, int len) {
        if (num % 10 == num) {
            return num;
        }
        int rem = num % 10;
        return rem * (int) (Math.pow(10, len - 1)) + helper(num / 10, len - 1);
    }

    /****************************************************************************** */

    // Question : Calculate the number of 0 in the number
    // Note: Special pattern how to pass value to above function
    // int count is 4 then it pass 4 to every function
    public static int count(int num, int count) {
        if (num == 0) {
            return count;
        }

        int rem = num % 10;
        if (rem == 0) {
            return count(num / 10, count + 1);
        } else {
            return count(num / 10, count);
        }

    }

    /************************************************************** */
    // Leetcode question :
    // Question :Given a number 14 how many steps require to make 0
    // Rule: 1:if num is even then divide by 2
    // 2:If num is odd substract by 1

    public static int Steps(int num) {
        return helper2(num, 0);
    }

    public static int helper2(int num, int steps) {
        if (num == 0) {
            return steps;
        }
        if (num % 2 == 0) {
            return helper2(num / 2, steps + 1);
        } else {
            return helper2(num - 1, steps + 1);
        }

    }

    /************************************************************************************** */
    // Types of recurance relation:
    // 1:Linear Recurance Relation (fibonacy :reason( we add or sub the value
    // linearly ))

    // Note:If we try to find the 50th fibo value then its require long time bez
    // repeated calculation is there this can solve by DP

    // 2:Divide and concurer Recurance relation (Binary Seatch : Reason ( we divide
    // it base on factor ))

}
