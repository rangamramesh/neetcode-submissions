class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
      val group = hashMapOf<String,MutableList<String>>()
      for(s in strs){
        val groupkey = s.toCharArray().sorted().toString()
        group.getOrPut(groupkey){mutableListOf()}.add(s)
      }
      return group.values.toList()
    }
}
