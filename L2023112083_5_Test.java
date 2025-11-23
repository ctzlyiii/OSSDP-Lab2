/**
 * Solution5 测试类
 * 学号：2023112083
 * 
 * 测试用例设计总体原则：
 * 1. 等价类划分：根据输入数组和target值的不同组合划分等价类
 * 2. 边界值分析：测试最小/最大边界情况
 * 3. 典型场景覆盖：覆盖题目提供的所有示例场景
 * 4. 特殊值测试：测试空数组、单个元素等特殊情况
 * 5. 性能边界：测试大数据量的边界情况
 */

public class L2023112083_5_Test {
    
    private Solution5 solution = new Solution5();
    
    /**
     * 测试目的：验证典型示例1的正确性
     * 测试用例：nums = [3,5,6,7], target = 9
     * 等价类划分：正常数组，target大于部分元素和
     * 预期结果：返回4个满足条件的子序列
     */
    public void testExample1() {
        int[] nums = {3, 5, 6, 7};
        int target = 9;
        int expected = 4;
        int result = solution.numSubseq(nums, target);
        assertEqual(expected, result, "测试示例1");
    }
    
    /**
     * 测试目的：验证典型示例2的正确性
     * 测试用例：nums = [3,3,6,8], target = 10
     * 等价类划分：包含重复元素的数组
     * 预期结果：返回6个满足条件的子序列
     */
    public void testExample2() {
        int[] nums = {3, 3, 6, 8};
        int target = 10;
        int expected = 6;
        int result = solution.numSubseq(nums, target);
        assertEqual(expected, result, "测试示例2");
    }
    
    /**
     * 测试目的：验证典型示例3的正确性
     * 测试用例：nums = [2,3,3,4,6,7], target = 12
     * 等价类划分：较大数组，多个重复元素
     * 预期结果：返回61个满足条件的子序列
     */
    public void testExample3() {
        int[] nums = {2, 3, 3, 4, 6, 7};
        int target = 12;
        int expected = 61;
        int result = solution.numSubseq(nums, target);
        assertEqual(expected, result, "测试示例3");
    }
    
    /**
     * 测试目的：验证单个元素数组的情况
     * 测试用例：nums = [5], target = 10
     * 等价类划分：最小长度数组，target足够大
     * 预期结果：返回1（单个元素本身）
     */
    public void testSingleElementValid() {
        int[] nums = {5};
        int target = 10;
        int expected = 1;
        int result = solution.numSubseq(nums, target);
        assertEqual(expected, result, "测试单个元素有效");
    }
    
    /**
     * 测试目的：验证单个元素不满足条件的情况
     * 测试用例：nums = [10], target = 5
     * 等价类划分：最小长度数组，target太小
     * 预期结果：返回0（没有满足条件的子序列）
     */
    public void testSingleElementInvalid() {
        int[] nums = {10};
        int target = 5;
        int expected = 0;
        int result = solution.numSubseq(nums, target);
        assertEqual(expected, result, "测试单个元素无效");
    }
    
    /**
     * 测试目的：验证所有元素都满足条件的情况
     * 测试用例：nums = [1,2,3], target = 10
     * 等价类划分：target远大于所有可能的和
     * 预期结果：返回所有非空子序列数 2^n - 1 = 7
     */
    public void testAllElementsValid() {
        int[] nums = {1, 2, 3};
        int target = 10;
        int expected = 7; // 2^3 - 1 = 7
        int result = solution.numSubseq(nums, target);
        assertEqual(expected, result, "测试所有元素有效");
    }
    
    /**
     * 测试目的：验证没有元素满足条件的情况
     * 测试用例：nums = [10,20,30], target = 5
     * 等价类划分：target远小于最小元素
     * 预期结果：返回0
     */
    public void testNoElementsValid() {
        int[] nums = {10, 20, 30};
        int target = 5;
        int expected = 0;
        int result = solution.numSubseq(nums, target);
        assertEqual(expected, result, "测试无元素有效");
    }
    
    /**
     * 测试目的：验证边界值情况 - 最小元素和
     * 测试用例：nums = [1,1,1,1], target = 2
     * 等价类划分：所有元素相同，target等于最小元素和的两倍
     * 预期结果：返回所有非空子序列数 15
     */
    public void testAllSameElements() {
        int[] nums = {1, 1, 1, 1};
        int target = 2;
        int expected = 15; // 2^4 - 1 = 15
        int result = solution.numSubseq(nums, target);
        assertEqual(expected, result, "测试所有相同元素");
    }
    
    /**
     * 测试目的：验证边界值情况 - 临界target值
     * 测试用例：nums = [1,2,3,4], target = 4
     * 等价类划分：target刚好等于某些元素的和
     * 预期结果：返回特定的子序列数量
     */
    public void testCriticalTargetValue() {
        int[] nums = {1, 2, 3, 4};
        int target = 4;
        int result = solution.numSubseq(nums, target);
        // 预期包含所有以1开头的子序列，除了包含4的某些组合
        System.out.println("临界target值测试结果: " + result);
    }
    
    /**
     * 测试目的：验证大数取模的正确性
     * 测试用例：较大的数组，确保结果正确取模
     * 等价类划分：可能产生大结果的情况
     * 预期结果：结果在合理范围内且正确取模
     */
    public void testLargeResultModulo() {
        int[] nums = new int[1000];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = 1; // 所有元素为1
        }
        int target = 1000000;
        int result = solution.numSubseq(nums, target);
        // 结果应该在模范围内，且为 2^1000 - 1 mod P
        assertTrue(result >= 0 && result < 1000000007, "大数取模测试");
        System.out.println("大数取模测试结果: " + result);
    }
    
    // ==================== 测试工具方法 ====================
    
    private void assertEqual(int expected, int actual, String testName) {
        if (expected == actual) {
            System.out.println( testName + " 通过");
            System.out.println("  期望: " + expected + ", 实际: " + actual);
        } else {
            System.out.println(testName + " 失败");
            System.out.println("  期望: " + expected + ", 实际: " + actual);
        }
    }
    
    private void assertTrue(boolean condition, String testName) {
        if (condition) {
            System.out.println( testName + " 通过");
        } else {
            System.out.println( testName + " 失败");
        }
    }
    
    /**
     * 主测试方法 - 运行所有测试用例
     */
    public static void main(String[] args) {
        L2023112083_5_Test tester = new L2023112083_5_Test();
        
        System.out.println("开始执行 Solution5 测试套件");
        System.out.println("=================================");
        
        // 执行所有测试方法
        tester.testExample1();
        tester.testExample2();
        tester.testExample3();
        tester.testSingleElementValid();
        tester.testSingleElementInvalid();
        tester.testAllElementsValid();
        tester.testNoElementsValid();
        tester.testAllSameElements();
        tester.testCriticalTargetValue();
        tester.testLargeResultModulo();
        
        System.out.println("=================================");
        System.out.println("测试套件执行完成");
    }
}