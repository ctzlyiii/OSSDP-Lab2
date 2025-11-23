import java.util.Arrays;

class Solution5 {
    static final int P = 1000000007;
    static final int MAX_N = 100005;

    int[] f = new int[MAX_N];

    public int numSubseq(int[] nums, int target) {
        pretreatment();
        Arrays.sort(nums);
        
        int ans = 0;
        int left = 0, right = nums.length - 1;
        
        while (left <= right) {
            if (nums[left] + nums[right] <= target) {
                ans = (ans + f[right - left]) % P;
                left++;
            } else {
                right--;
            }
        }
        return ans;
    }

    public void pretreatment() {
        f[0] = 1;
        for (int i = 1; i < MAX_N; i++) {
            f[i] = (f[i - 1] * 2) % P;
        }
    }

    // 添加 main 方法用于测试
    public static void main(String[] args) {
        Solution5 solution = new Solution5();
        
        // 测试示例1
        int[] nums1 = {3, 5, 6, 7};
        int target1 = 9;
        System.out.println("示例1结果: " + solution.numSubseq(nums1, target1) + " (期望: 4)");
        
        // 测试示例2
        int[] nums2 = {3, 3, 6, 8};
        int target2 = 10;
        System.out.println("示例2结果: " + solution.numSubseq(nums2, target2) + " (期望: 6)");
        
        // 测试示例3
        int[] nums3 = {2, 3, 3, 4, 6, 7};
        int target3 = 12;
        System.out.println("示例3结果: " + solution.numSubseq(nums3, target3) + " (期望: 61)");
    }
}