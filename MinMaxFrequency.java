public class MinMaxFrequency {
    public static void main(String[] args) {
        int[] arr = {3, 5, 1, 2, 1, 5, 1, 7, 7, 7, 5};

        int min = arr[0], max = arr[0];
        int minCount = 0, maxCount = 0;

        // Find min and max
        for (int num : arr) {
            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }

        // Count frequencies of min and max
        for (int num : arr) {
            if (num == min) {
                minCount++;
            }
            if (num == max) {
                maxCount++;
            }
        }

        System.out.println("Minimum element: " + min + ", Frequency: " + minCount);
        System.out.println("Maximum element: " + max + ", Frequency: " + maxCount);

        System.out.println("Minicount Frequency: " + minCount);
        System.out.println("Maxicount Frequency: " + maxCount);
    }
}
