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