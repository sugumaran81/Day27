import java.util.ArrayList;
import java.util.List;

public class permutations {

    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), nums, new boolean[nums.length]);
        return result;
    }

    private static void backtrack(List<List<Integer>> result,
                                  List<Integer> current,
                                  int[] nums,
                                  boolean[] used) {

        // Base case: one permutation is formed
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Try every unused number
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }

            used[i] = true;
            current.add(nums[i]);

            backtrack(result, current, nums, used);

            // Backtrack
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {

        int[] nums1 = {1, 2, 3};
        int[] nums2 = {0, 1};
        int[] nums3 = {1};

        System.out.println("Permutations of [1,2,3]:");
        System.out.println(permute(nums1));

        System.out.println("\nPermutations of [0,1]:");
        System.out.println(permute(nums2));

        System.out.println("\nPermutations of [1]:");
        System.out.println(permute(nums3));
    }
}