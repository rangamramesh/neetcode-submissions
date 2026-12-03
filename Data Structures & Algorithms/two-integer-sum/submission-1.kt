class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
      val seen = hashMapOf<Int,Int>()
      for(i in nums.indices){
        val diff = target - nums[i]
        if(seen.containsKey(diff)) return intArrayOf(seen[diff]!!,i)
        else seen[nums[i]]=i
      }
      return intArrayOf()
    }
}
