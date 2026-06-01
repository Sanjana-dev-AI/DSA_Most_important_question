import java.util.*;

public class ProductOfArrExceptedSelf {

    public static int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int product = 1;

        for(int i = 0; i < n; i++) {
            product = product * nums[i];
        }

        int[] ans = new int[n];

        for(int i = 0; i < n; i++) {
            ans[i] = product / nums[i];
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4};

        int[] result = productExceptSelf(arr);

        for(int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}