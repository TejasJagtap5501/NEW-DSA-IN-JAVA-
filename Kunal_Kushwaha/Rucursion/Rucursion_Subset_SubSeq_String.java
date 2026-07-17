
public class Rucursion_Subset_SubSeq_String {

    // Q1: Remove a from string ( with simple method )
    public static void Remove(String str) {
        String n = new String();

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != 'a') {
                n += str.charAt(i);
            }
        }
        System.out.println(n.toString());

    }

    /* +++++++++++++++++++++++++++++++++++++++++++++++ */
    // With recursion remove the a from the stirng
    static StringBuilder sb2 = new StringBuilder();

    public static void Remove2(String str, int i) {
        if (i == str.length()) {
            return;
        }
        if (str.charAt(i) != 'a') {
            sb2.append(str.charAt(i));
        }
        Remove2(str, i + 1);

    }

    /******************************************************************** */
    // VVV IMP pattern:
    // Note:subset : for array
    // subseq:for string
    // Subset Pattern:The Pattern Taking sum element and removing some element
    // Eg:Str=abc
    // Subset:a,b,c,ab,bc,ac,abc

    // Include: its taken
    // Exclude: its not taken
    // logic :Eg ; String = abc
    // initially : p is empty and up is = abc
    // 1:Takes first charter from stirng
    // 2: There is two branches in tree
    // a: a is taken ( a/bc )
    // b:a is not taken ( " "/bc )
    // 3:left branch (a/bc ) so for b there is two choice
    // a: b is taken ( ab/c )
    // b: b is not taken( a/c)
    // 4:Right branch( " "/bc)
    // a:b is taken : ( b/c )
    // b: b is not taken : ( " "/c )
    // 5:continue for c
    // 6: Ii will continue until all charter are include or exclude and right side
    // in leaf contain null vlaue

    // p=process , up=unprocess ( original string )
    public static void subString(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        subString(p + ch, up.substring(1));
        subString(p, up.substring(1));
    }

    /***************************************************************** */
    // Question: Get the asci value of char
    public static void Asci() {
        char ch = 'a';
        char CH = 'A';
        System.out.println(ch); // Output: a
        System.out.println(ch + 0); // O: 97
        System.out.println((int) (ch)); // O: 97
        System.out.println((char) ('a' + 1));
    }

    /******************************************************************** */
    // Permutation : Find the possible position
    // Eg: String = abc
    // permutation: abc, acb, acb , bac , bca ...etc;

    public static void Permutation(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

    }

    /******************************************************************* */
    // Leetcode : Problem 17
    // PhonePad Problem
    // Given a string containing digits from 2-9 inclusive, return all possible
    // letter combinations that the number could represent. Return the answer in any
    // order.
    // A mapping of digits to letters (just like on the telephone buttons) is given
    // below. Note that 1 does not map to any letters.
    // Example 1:
    // Input: digits = "23"
    // Output: ["ad","ae","af","bd","be","bf","cd","ce","cf"]
    // Example 2:

    // Input: digits = "2"
    // Output: ["a","b","c"]

    // Note: 1 = abc , 2=def , 3=ghi etc

    // Steps to understand :
    // 1:you are at main root ( " "/"12")
    // 2:Take 1 and convert it char to integer ( line 121)
    // 3:in 1 = 012 ( formula = digit-1 * 3 for access the first index)
    // 4:use loop for travel 1 from index 0 to 2
    // 5:add first index value to p Eg : ( Pad( "a"/2))
    // ("","12")
    // / | \
    // a b c
    // ("a","2") ("b","2") ("c","2")
    // / | \ / | \ / | \
    // d e f d e f d e f
    // ad ae af bd be bf cd ce cf
    static int count = 0;

    public static void Pad(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            count++;
            return;
        }
        int digit = up.charAt(0) - '0';
        for (int i = (digit - 1) * 3; i < digit * 3; i++) {
            char ch = (char) ('a' + i);
            Pad(p + ch, up.substring(1));
        }
    }

    /***************************************************************** */
    // Question : IN dice input is 4 then we have to calculate the number of
    // possible addition ( calculate possible number which can make 4 by addition)

    // Eg: ( 1,3) , ( 2,2),(4,0) etc;

    public static void Dice(String p, int target) {
        if (target == 0) {
            System.out.println(p);
            return;
        }

        for (int i = 1; i <= 6 && i <= target; i++) {
            Dice(p + i, target - i);
        }
    }

    /***************************************************************** * */
    /*********************************************************************** */

    public static void main(String args[]) {
        // String str = "bacdkala";
        // Remove2(str, 0);
        // System.out.println(sb2);

        // subString(" ", "abc");

        // Asci();

        // Permutation(" ", "abc");

        // Pad(" ", "12");
        // System.out.println(count);

        Dice(" ", 4);

    }

}
