class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
     val anagramGroups = HashMap<String, MutableList<String>>()
     for(s in strs){
       val key = s.toCharArray().sorted().joinToString("")
       anagramGroups.getOrPut(key){ mutableListOf()}.add(s) 
     }
     return anagramGroups.values.toMutableList()
    }
}
