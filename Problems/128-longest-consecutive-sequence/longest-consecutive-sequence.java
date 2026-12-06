class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums.length == 0 || nums == null) {
            return 0;
        }

        Set<Integer> set = new HashSet<>();

        for(int n : nums) {
            set.add(n);
        }

        int max = 0;
        for(int num : set) {
            if(!set.contains(num - 1)) {
                int curr = num;
                int streak = 1;

                while(set.contains(curr + 1)) {
                    streak++;
                    curr++;
                }

                max = Math.max(max, streak);
            }
        }

        return max;
    }
}