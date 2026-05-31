public class MissingNo {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 6, 3, 7, 8};
        int n = arr.length + 1;
        int n_xor = n;
        for (int i = 0; i < arr.length; i++) {
            n_xor = n_xor ^ (i + 1);
            n_xor = n_xor ^ arr[i];
        }
        System.out.println(n_xor);
    }
}