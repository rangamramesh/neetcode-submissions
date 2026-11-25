class Solution {
    fun isValidSudoku(board: Array<CharArray>): Boolean {
     val rows = Array(9){HashSet<Char>(9)}
      val columns = Array(9){HashSet<Char>(9)}
      val boxes = Array(9){HashSet<Char>(9)}

      for(i in 0..8){
        for(j in 0..8){
         val char = board[i][j]
         if (char == '.') continue

          val boxIndex = (i/3)*3 + j/3

           if(!rows[i].add(char) || !columns[j].add(char) || !boxes[boxIndex].add(char))
             return false
        }
      }

      return true
    }

}
