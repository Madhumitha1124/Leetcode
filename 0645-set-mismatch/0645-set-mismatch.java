class Solution {
    public int[] findErrorNums(int[] nums) {
         int l = nums.length;
        int total = l * (l + 1) / 2;
        int sum = 0;
        int[] count = new int[l + 1];
        int duplicate = -1;

        for (int n : nums) {
            sum += n;
            count[n]++;
            if (count[n] > 1) {
                duplicate = n;
            }
        }

        int miss = total - sum + duplicate;
        return new int[]{duplicate, miss};
    }
}