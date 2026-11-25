class Solution {
    fun longestConsecutive(nums: IntArray): Int {
        var res = 0
        val store = nums.toSet()

        for (num in nums) {
            if((num-1) !in store){
            var streak = 0
            var curr = num
            while (curr in store) {
                streak++
                curr++
            }
            res = maxOf(res, streak)
            }
        }
        return res
    }
}