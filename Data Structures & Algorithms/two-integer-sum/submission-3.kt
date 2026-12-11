class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
      val seen = hashMapOf<Int,Int>()
      for((i,num) in nums.withIndex()){
        val need = target - num
        seen[need]?.let{ return intArrayOf(it,i)}
        seen[num]=i
      }
      return intArrayOf()
    }
}
