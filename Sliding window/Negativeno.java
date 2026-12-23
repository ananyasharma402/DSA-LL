import java.util.Queue;
import java.util.LinkedList;;
public class Negativeno {

    public static void main(String[] args) {

        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;

        Queue<Integer> q = new LinkedList<>();

        // Store indices of negative numbers
        for (int i = 0; i < k; i++) {
            if (arr[i] < 0) {
                q.add(i);
            }
        }

        // First window answer
        if (q.isEmpty()) {
            System.out.print("0 ");
        } else {
            System.out.print(arr[q.peek()] + " ");
        }

        // Remaining windows
        for (int i = k; i < arr.length; i++) {

            // Remove negative index outside window
            while (!q.isEmpty() && q.peek() <= i - k) {
                q.poll();
            }

            // Add new negative number
            if (arr[i] < 0) {
                q.add(i);
            }

            // Print first negative
            if (q.isEmpty()) {
                System.out.print("0 ");
            } else {
                System.out.print(arr[q.peek()] + " ");
            }
        }
    }
}


