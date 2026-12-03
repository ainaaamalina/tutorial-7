//SECTION B QUESTION 10
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class StackQueue {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

		System.out.print("Enter number of test cases: ");
		int t = sc.nextInt();
		sc.nextLine();
		
		for (int k = 0; k < t; k++) {
		    System.out.print("Enter string " + (k + 1) + ": ");
		    String line = sc.nextLine();
		    while (line.trim().isEmpty()) {   
		        line = sc.nextLine();
		    }
  

            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (int i = 0; i < line.length(); i++) {
                char ch = line.charAt(i);
                if (Character.isLetter(ch)) {
                    stack.push(ch);
                } else if (ch == '*') {
                    if (!stack.isEmpty()) {
                        queue.add(stack.pop());
                    }
                }
            }

            StringBuilder out = new StringBuilder("[");
            for (int i = stack.size() - 1; i >= 0; i--) {
                out.append(" ").append(stack.get(i));
            }
            out.append(" ]");

            out.append(" [");
            for (char c : queue) {
                out.append(" ").append(c);
            }
            out.append(" ]");

            System.out.println(out);
        }
        sc.close();
    }
}
