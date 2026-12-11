class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
       val countMap = HashMap<Int,Int>()
       for(num in nums){
        countMap[num] = (countMap[num]?:0)+1
       }
       val priorty = PriorityQueue<Int>(compareBy<Int>{countMap.getValue(it)})
       for(num in countMap.keys){
        priorty.add(num)
        if(priorty.size>k){
            priorty.poll()
        }
       }
       return priorty.toIntArray()
    }
}
