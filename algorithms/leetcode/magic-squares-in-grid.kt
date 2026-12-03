class Solution {
    fun numMagicSquaresInside(grid: Array<IntArray>): Int {
        val m = grid.size
        val n = grid[0].size

        var count = 0

        for (x1 in 0 until m - 2) {
            for (y1 in 0 until n - 2) {
                val distinct = IntArray(16)
                var firstSum = 0
                var error = false
                for (i in 0..2) {
                    var rowSum = 0
                    for (j in 0..2) {
                        val curr = grid[x1 + i][y1 + j]
                        distinct[curr] = 1
                        rowSum += curr
                    }
                    if (i == 0) firstSum = rowSum
                    else if (firstSum != rowSum) error = true
                }
                if (error) continue
                // print("rowSum pass\n")
                var total = 0
                for (i in 1..9) {
                    total += distinct[i]
                }
                if (total != 9) continue
                // print("distinct pass\n")

                for (i in 0..2) {
                    var colSum = 0
                    for (j in 0..2) {
                        val curr = grid[x1 + j][y1 + i]
                        colSum += curr
                    }
                    if (firstSum != colSum) error = true
                }
                if (error) continue
                // print("colSum pass\n")

                val diagSum1 = grid[x1][y1] + grid[x1 + 1][y1 + 1] + grid[x1 + 2][y1 + 2]
                if (firstSum != diagSum1) continue
                // print("diagSum1 pass\n")
                
                val diagSum2 = grid[x1 + 2][y1] + grid[x1 + 1][y1 + 1] + grid[x1][y1 + 2]
                if (firstSum != diagSum2) continue
                // print("diagSum2 pass\n")

                count++
            }
        }

        return count
    }
}