//SECTION B QUESTION 11
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class PalindromePhrase {

    static boolean isPalindrome(String s) {
        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

      
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                ch = Character.toLowerCase(ch);
                stack.push(ch);
                queue.add(ch);
            }
        }

      
        while (!stack.isEmpty()) {
            if (stack.pop() != queue.remove()) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of test cases: ");
        int t = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < t; i++) {
            System.out.print("Enter phrase " + (i + 1) + ": ");
            String line = sc.nextLine();
            System.out.println(isPalindrome(line) ? "Yes" : "No");
        }
        sc.close();
    }
}
