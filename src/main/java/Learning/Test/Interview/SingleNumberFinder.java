package Learning.Test.Interview;

import java.util.HashMap;
import java.util.Map;

public class SingleNumberFinder {
    public static void main(String[] args) {
        // 测试用例
        int[] test1 = {2, 3, 4, 2, 4};
        int[] test2 = {1, 1, 2, 3, 3, 4, 4};
        int[] test3 = {7};
        int[] test4 = {5, 3, 5, 2, 2, 8, 3};

        System.out.println("=== 测试1 ===");
        findSingleNumberWithPosition(test1);
        verifyResult(test1, findSingleNumber(test1));

        System.out.println("\n=== 测试2 ===");
        findSingleNumberWithPosition(test2);
        verifyResult(test2, findSingleNumber(test2));

        System.out.println("\n=== 测试3 ===");
        findSingleNumberWithPosition(test3);
        verifyResult(test3, findSingleNumber(test3));

        System.out.println("\n=== 测试4 ===");
        findSingleNumberWithPosition(test4);
        verifyResult(test4, findSingleNumber(test4));
    }
    /**
     * 使用异或运算找出只出现一次的数字
     * 异或性质：a ^ a = 0, a ^ 0 = a, 异或满足交换律和结合律
     */
    public static int findSingleNumber(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("数组不能为空");
        }
        
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }
    
    /**
     * 找出只出现一次的数字及其位置
     */
    public static void findSingleNumberWithPosition(int[] nums) {
        if (nums == null || nums.length == 0) {
            System.out.println("数组为空");
            return;
        }
        
        // 第一步：找出只出现一次的数字
        int singleNumber = findSingleNumber(nums);
        
        // 第二步：找出该数字在数组中的位置
        int position = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == singleNumber) {
                position = i;
                break;
            }
        }
        
        System.out.println("只出现一次的数字: " + singleNumber);
        System.out.println("在数组中的位置: " + position + " (索引从0开始)");
    }
    
    /**
     * 验证结果的方法：统计每个数字的出现次数
     */
    public static void verifyResult(int[] nums, int expectedSingle) {
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }
        
        System.out.println("验证结果:");
        for (Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
            System.out.println("数字 " + entry.getKey() + " 出现次数: " + entry.getValue());
            if (entry.getValue() == 1) {
                System.out.println("✓ 验证通过: " + entry.getKey() + " 确实只出现一次");
            }
        }
    }


}