class Solution:
    def longestPalindrome(self, s: str) -> str:
        if not s:
            return ""

        start, max_len = 0, 0

        def expand(left: int, right: int) -> int:
            while left >= 0 and right < len(s) and s[left] == s[right]:
                left -= 1
                right += 1
            # Length of palindrome is (right - 1) - (left + 1) + 1
            return right - left - 1

        for i in range(len(s)):
            len1 = expand(i, i)       # Odd-length palindromes
            len2 = expand(i, i + 1)   # Even-length palindromes
            curr_len = max(len1, len2)

            if curr_len > max_len:
                max_len = curr_len
                # Calculate the 0-indexed start boundary
                start = i - (curr_len - 1) // 2

        return s[start:start + max_len]