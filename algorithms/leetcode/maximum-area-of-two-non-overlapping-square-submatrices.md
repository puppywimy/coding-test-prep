### 문제 및 풀이 날짜

- https://leetcode.com/problems/maximum-area-of-two-non-overlapping-square-submatrices
- 2026-12-01

### 문제 분석 요약

2차원 누적합?

### 제한 사항

- `mat.length == m`
- `mat[i].length == n`
- `1 <= m, n <= 500`
- `mat[i][j]` is either 0 or 1.

### 알고리즘 설계

처음에는 거의 4중 for문으로 각 정사각형 시작점(x1, y1)에 대해 정사각형이 들어갈 수 있는지를 일일이 확인했다. 그러고는 첫 번째로 찾은 정사각형 자리를 0으로 채우고(방문 표시) 두 번째 정사각형 자리를 찾는 방식이었다. 하지만 다음과 같은 반례가 있었다.

```
0 1 1 0
1 1 1 1
1 1 1 1
```

내 코드는 다음과 같이 첫 번째 정사각형 자리를 찾아 두 번째 정사각형이 들어갈 수 없는 경우로 판단했다.

```
0 0 0 0
1 0 0 1
1 1 1 1
```

그래서 모든 정사각형 자리에 대해 순회하며 정사각형 두 개가 들어갈 수 있는지 탐색하려고 했는데, 내 방식으로는 시간 초과였다.

내 방식에서 시간 복잡도를 개선할 수 있는 곳은 두 군데였다.<br><br>

**1. 정사각형 겹침 판단**

정사각형의 겹침은 꼭 각 정사각형 자리에 첫 번째 정사각형을 표시하는 방식으로 판단할 필요가 없었다.

두 정사각형의 **행 범위와 열 범위 중 하나라도 겹치지 않는다**는 것을 알면 사각형이 겹치지 않는다는 것을 알 수 있기 때문이다.

<img width="615" height="380" alt="image" src="https://github.com/user-attachments/assets/327bbfa4-3a96-4002-a412-9db7a7ba14fa" />

여기서 더 나아가 각 정사각형 자리들의 시작점의 행 번호 최솟값과 최댓값, 열 번호 최솟값과 최댓값만 알면 겹치지 않는 짝이 있는지 더 빠르게 알 수 있었다.

행 번호 최솟값과 최댓값의 차가 k보다 크거나 같은지로 행 범위가 겹치지 않는 짝이 있는지 여부를, 열 번호 최솟값과 최댓값으로 열 범위가 겹치지 않는 짝이 있는지 여부를 알 수 있다. (행 범위가 겹치지 않는 짝은 무조건 겹치지 않는다. 열 범위도 마찬가지)<br><br>

**2. 정사각형 자리 판단**

그리고 정사각형이 들어갈 수 있는 자리는 누적합으로 O(1)의 시간 복잡도로 구할 수 있었다. (물론 누적합을 구할 때 O(n^2))

2차원 누적합 테이블을 구해 정사각형 안의 누적합이 k\*k인지 확인하는 방식이다.<br><br>

### 코드

```kt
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
```

### 시간 복잡도

$$O(n^3)$$

### 느낀점 or 기억할 정보

- 개인적으로 많이 어려웠던 문제다..
- 이번에 시간 복잡도를 줄이기 위해 활용한 방법을 알아두면 좋을 것 같다.
