package Learning.Test.Interview;

import java.util.HashMap;
import java.util.Map;

public class SingleNumberFinders {
    public static void main(String[] args) {
        int[] test1 = {2, 3, 4, 2, 4};
        int[] test2 = {1, 1, 2, 3, 3, 4, 4};
        int[] test3 = {7};
        int[] test4 = {5, 3, 5, 2, 2, 8, 3};

        System.out.println("-----------------------------------------------------------");
        findSingleNumber(test1);
        findSingleNumberWithPosition(test1);
        verifyResult(test1, findSingleNumber(test1));
    }

    private static void verifyResult(int[] nums, int expectedSingle) {
        HashMap<Integer, Integer> countMap  = new HashMap<>();
        for(Integer i : nums){
            countMap.put(i, countMap.getOrDefault(i, 0) + 1);
        }
        System.out.println("验证结果:");
        for(Map.Entry<Integer,Integer>entry: countMap.entrySet()){
            System.out.println("数字 " + entry.getKey() + " 出现次数: " + entry.getValue());
            if (entry.getValue() == 1) {
                System.out.println("✓ 验证通过: " + entry.getKey() + " 确实只出现一次");
            }
        }
    }

    private static void findSingleNumberWithPosition(int[] nums) {
        if (nums == null||nums.length==0) {
            System.out.println(" array is empty");
            return;
        }
        int singleNumber = findSingleNumber(nums);
        int position=-1;
        for (int i=0;i<nums.length;i++) {
            if (nums[i]==singleNumber) {
                position=i;
                break;
            }
        }
        System.out.println("只出现一次的数字: " + singleNumber);
        System.out.println("在数组中的位置: " + position + " (索引从0开始)");
    }

    private static int findSingleNumber(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        int result = 0;
        for(int num : nums){
            result += num;
        }
        return result;

    }
}
