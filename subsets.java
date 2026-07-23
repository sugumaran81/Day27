import java.util.ArrayList;
import java.util.List;

public class subsets {

    public static List<List<Integer>> Subsets(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);

        return result;
    }

    private static void backtrack(int[] nums, int index,
                                  List<Integer> current,
                                  List<List<Integer>> result) {

        // Add current subset
        result.add(new ArrayList<>(current));

        // Generate remaining subsets
        for (int i = index; i < nums.length; i++) {

            current.add(nums[i]);

            backtrack(nums, i + 1, current, result);

            // Backtrack
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {

        int[] nums1 = {1, 2, 3};
        int[] nums2 = {0};

        System.out.println("Subsets of [1,2,3]:");
        System.out.println(Subsets(nums1));

        System.out.println("\nSubsets of [0]:");
        System.out.println(Subsets(nums2));
    }
}