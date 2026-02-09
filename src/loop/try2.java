package loop;

public class try2 {
    static void printFib(int n) {
        if (n < 1) {
            System.out.println("Invalid Number of terms");
            return;
        }

        int prev1 = 1;
        int prev2 = 0;

        System.out.print(prev2 + " ");
        if (n == 1)
            return;

        System.out.print(prev1 + " ");

        // Print 3rd number onwards using
        // the recursive formula
        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
            System.out.print(curr + " ");
        }
    }

    // Driver code
    public static void main(String[] args) {
        int n = 9;
        printFib(n);
    }
}