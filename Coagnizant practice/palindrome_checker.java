import java.util.Scanner;

public class palindrome_checker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        // first step is to remove ny non alphaanumeric characters in then and if any
        // upper case is there convert it into lovercase

        String s1 = "";

        for (int i = 0; i < s.length(); i++) {
            if ((s.charAt(i) >= 'a' && s.charAt(i) <= 'z')) {
                s1 += s.charAt(i);
            } else if (s.charAt(i) >= 'A' && s.charAt(i) <= 'Z') {
                s1 += (char) s.charAt(i) + 32;
            }
        }

        // now my work is to check if the string s1 is palindrome

        // means if the reverse and the current string is same or not

        String s2 = s1;

        StringBuilder sb = new StringBuilder(s1);

        String reversed = sb.reverse().toString();

        if (s2.equals(reversed)) {
            System.out.println("YES IT IS AN PALINDRONE ");
        } else {
            System.out.println("NOPE THIS IS NOT AN PALINDROME");
        }
    }
}
