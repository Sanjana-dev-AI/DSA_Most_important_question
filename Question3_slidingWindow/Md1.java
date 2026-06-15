public class Md1 {
    public static int[] SlidingWindow(int arr[]) {
        int n = arr.length;
        if (n < 3) {
            return arr;
        }
        int[] max = new int[n - 2];
        int i = 0;
        int j = 1;
        int m = 2;

        while (m < n) {
            int maxAns = Math.max(arr[i], Math.max(arr[j], arr[m]));
            max[i] = maxAns
            i++;
            j++;
            m++;
        }
        return max;
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 5,7,8};
        int[] result = SlidingWindow(arr);
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}