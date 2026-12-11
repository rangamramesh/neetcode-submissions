class Solution {
    fun longestConsecutive(nums: IntArray): Int {
       val numSet = nums.toHashSet()
       var best = 0
       var currentBest = 0
       for(num in nums){
        if(num-1 in numSet) continue
        var length =1
        while(num+length in numSet) length++
        best = maxOf(best,length)
       } 
       return best
    }
}
