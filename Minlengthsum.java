public class Minlengthsum {

    public static void main(String[] args) {

        int[] arr = {1, 4, 45, 6, 0, 19};
        int x = 51;

        int sum = 0;
        int start = 0;
        int minLength = Integer.MAX_VALUE;

        for (int end = 0; end < arr.length; end++) {

            sum += arr[end];

            while (sum > x) {

                minLength = Math.min(minLength, end - start + 1);

                sum -= arr[start];
                start++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            System.out.println("No subarray found");
        } else {
            System.out.println("Smallest subarray length: " + minLength);
        }
    }
}


