class Solution {
    public boolean kLengthApart(int[] nums, int k) {
        boolean started = false;
        int count = 0;
        for (int x : nums) {
            if (x == 1) {
                if (started) {
                    if (count < k) {
                        return false;
                    }
                    count = 0;
                } else started = true;
            } else if (started) {
                count++;
            }
        }
        return true;
    }
}