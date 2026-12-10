import java.util.*;

public class Replace_Ele_Array {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int j = 0; j < operations.length; j++) {
            int oldValue = operations[j][0];
            int newValue = operations[j][1];
            int index = map.get(oldValue);
            nums[index] = newValue;
            map.remove(oldValue);
            map.put(newValue, index);
        }
        return nums;
    }

    public static void main(String[] args) {
        Replace_Ele_Array rea = new Replace_Ele_Array();
        int[] nums = new int[] { 1, 2 };
        int[][] operations = new int[][] { { 1, 3 }, { 2, 1 }, { 3, 2 } };
        System.out.println(Arrays.toString(rea.arrayChange(nums, operations)));

    }
}
