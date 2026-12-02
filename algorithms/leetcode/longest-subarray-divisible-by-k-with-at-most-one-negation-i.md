### 문제 및 풀이 날짜

- https://leetcode.com/problems/longest-subarray-divisible-by-k-with-at-most-one-negation-i
- 2026-12-02

### 문제 분석 요약

배열 순회 구현?

### 제한 사항

- `1 <= nums.length <= 1000`
- `-10^5 <= nums[i] <= 10^5`
- `1 <= k <= 10^5`

### 알고리즘 설계

가장 단순하게 생각했을 때, 부분 배열의 크기를 줄여가며 부분 배열의 합을 구하고 k로 나눠떨어지는지 확인, 부분 배열 안을 순회하며 각 원소들을 반전시켰을 때 k로 나눠떨어지는지 확인하는 방식으로 구현할 수 있을 것이라 생각했다.

다만 시간 복잡도가 O(n^3) 정도가 될 것 같아 제한 사항 내 풀기 어려울 거라 생각했는데, 우선은 구현해보고 최적화할 수 있는 곳을 찾아보는 게 쉬울 것 같다고 생각했다.

(배열의 합을 구하고 안을 순회하며 반전시키는 로직을 먼저 작성하고 부분 배열의 크기를 줄여가는 부분을 작성하는 순서로 구현하다가, 부분 배열의 크기를 반환하는 것이 아닌 전체 배열의 크기를 반환하는 실수를 했다.)

다행히 처음 생각한 방식으로 시간 초과가 나지 않고 통과했다.

### 코드

```kt
class Solution {
    fun longestSubarray(nums: IntArray, k: Int): Int {
        for (i in 0 until nums.size) {
            val subarraySize = nums.size - i
            for (startIndex in 0..i) {
                var tot = 0
                for (j in 0 until subarraySize) {
                    val index = startIndex + j
                    tot += nums[index]
                }
                if (tot % k == 0) return subarraySize
                for (j in 0 until subarraySize) {
                    val index = startIndex + j
                    val tem = tot - nums[index] * 2
                    if (tem % k == 0) return subarraySize
                }
            }
        }
        return 0
    }
}
```

### 시간 복잡도

$$O(n^3)$$

$$T = \sum_{i=1}^{n} 2i(n - i + 1) = \frac{n(n+1)(n+2)}{3}$$

연산량 계산이 조금 복잡하긴 한데 대략 (n^3)/3이 나와서 시간 초과가 되지 않았던 것이었다.
