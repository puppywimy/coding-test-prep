class Solution {
    fun maxArea(mat: Array<IntArray>): Int {
        val m = mat.size
        val n = mat[0].size
        val P = Array(m + 1) { IntArray(n + 1) }

        for (i in 0 until m) {
            for (j in 0 until n) {
                P[i + 1][j + 1] = mat[i][j] + P[i][j + 1] + P[i + 1][j] - P[i][j]
            }
        }

        var k = 1
        while (true) {
            var minRow = mat.size
            var maxRow = -1
            var minCol = mat[0].size
            var maxCol = -1

            for (x1 in 0 until m - (k - 1)) {
                for (y1 in 0 until n - (k - 1)) {
                    if (mat[x1][y1] != 1) continue

                    var area = P[x1 + k][y1 + k] - P[x1][y1 + k] - P[x1 + k][y1] + P[x1][y1]
                    if (area == k*k) {
                        if (minRow > x1) minRow = x1
                        if (maxRow < x1) maxRow = x1
                        if (minCol > y1) minCol = y1
                        if (maxCol < y1) maxCol = y1
                    }
                }
            }

            if (maxRow - minRow < k && maxCol - minCol < k) return (k - 1) * (k - 1)
            
            k++
        }
    }
}