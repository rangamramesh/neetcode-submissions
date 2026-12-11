class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
      val seen = hashMapOf<Int,Int>()
      for((i,num) in nums.withIndex()){
        val need = target - num
        if(need in seen) return intArrayOf(seen[need]!!,i)
        seen[num]=i
      }
      return intArrayOf()
    }
}
