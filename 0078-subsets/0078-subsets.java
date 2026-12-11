import java.util.*;

class Solution {

    List<List<Integer>> result = new ArrayList<>();

    void printSubsets(int[] arr, List<Integer> ans, int i) {

        if (i == arr.length) {
            result.add(new ArrayList<>(ans));
            return;
        }
        ans.add(arr[i]);
        printSubsets(arr, ans, i + 1);
        ans.remove(ans.size() - 1);
        printSubsets(arr, ans, i + 1);
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        printSubsets(nums, ans, 0);
        return result;
    }
}