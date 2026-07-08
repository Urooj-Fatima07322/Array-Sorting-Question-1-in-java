import java.util.Arrays;

public class sorting {
    public static void main(String[] args) {
        int[] arr = {10, 20, 10, 30, 20, 40};

        Arrays.sort(arr);

        System.out.println("Unique sorted array:");

        System.out.print(arr[0] + " ");

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[i - 1]) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}