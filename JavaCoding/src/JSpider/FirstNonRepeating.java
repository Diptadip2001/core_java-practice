package JSpider;

public class FirstNonRepeating {
    public static void firstNonRepeating(int arr[]) {
        boolean result[] = new boolean[arr.length];
        for (int i = 0; i < arr.length; i++) {
            int count = 1;
            for (int j = 0; j < arr.length; j++) {
                if (i != j && arr[i] == arr[j]) {
                    count++;
                    result[i] = true;
                    break;
                }
            }
            if (!result[i] && count == 1) {
                System.out.println("First non-repeating element: " + arr[i]);
                return;
            }
        }
        System.out.println("No non-repeating element found");
    }

    public static void main(String[] args) {
        int arr[] = {1, 1, 1, 2, 2, 4, 5, 6, 5, 6};
        firstNonRepeating(arr);
    }
}
