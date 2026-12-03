### 문제 및 풀이 날짜

- https://leetcode.com/problems/magic-squares-in-grid
- 2026-12-03

### 문제 분석 요약

완전 탐색

### 제한 사항

- `row == grid.length`
- `col == grid[i].length`
- `1 <= row, col <= 10`
- `0 <= grid[i][j] <= 15`

### 알고리즘 설계

가장 단순한 방법을 생각했을 때, `(0, 0)`부터 `(m - 2, n - 2)`까지 순회하며 현재 좌표를 시작점으로 하는 3 \* 3 부분 행렬이 마법 상자(?)인지 확인하는 방법이 있었다.

이는 단순히 중첩해서 순회하는 방법으로 시간 복잡도가 문제일 것이라 생각했는데, 제한 사항에 따르면 최악의 연산량은

```
8(최악의 m - 2) * 8(최악의 n - 2) * (
   9(행1~3의 합 확인) + 9(열1~3의 합 확인) + 6(두 대각의 합 확인)
)
= 1500쯤?
```

으로 충분히 통과할 수 있는 풀이였다.

최악의 연산량 계산을 1~9의 distinct한 숫자로 구성되어 있는지 확인하는 로직의 연산량을 제외하고 했으나, 실제로 구현해보니 크게 의미있는 복잡도를 가지진 않았다.

### 코드

```kt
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
```

### 시간 복잡도

$$O(n^2)$$

### 느낀점 or 기억할 정보

- 마법 상자가 아니라 마방진이었다..
