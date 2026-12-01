import math

class Solution:
    def getPermutation(self, n: int, k: int) -> str:
        # Create a list of numbers from 1 to n
        numbers = [str(i) for i in range(1, n + 1)]
        
        # Convert k to 0-indexed
        k -= 1
        
        # Precompute (n - 1)! factorials
        fact = math.factorial(n - 1)
        
        permutation = []
        
        for i in range(n, 0, -1):
            # Find the index of the current digit
            index = k // fact
            permutation.append(numbers.pop(index))
            
            # Update k for the next position
            if i > 1:
                k %= fact
                fact //= (i - 1)
                
        return "".join(permutation)