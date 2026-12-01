#include <stdlib.h>

/**
 * Return an array of arrays of size *returnSize.
 * The sizes of the arrays are returned as *returnColumnSizes array.
 * Note: Both returned array and *columnSizes array must be malloced, assume caller calls free().
 */
int** generateMatrix(int n, int* returnSize, int** returnColumnSizes) {
    // Set the return size of the matrix (n rows)
    *returnSize = n;
    
    // Allocate memory for the row pointers and column sizes
    int** matrix = (int**)malloc(n * sizeof(int*));
    *returnColumnSizes = (int*)malloc(n * sizeof(int));
    
    for (int i = 0; i < n; i++) {
        matrix[i] = (int*)malloc(n * sizeof(int));
        (*returnColumnSizes)[i] = n;
    }
    
    int top = 0, bottom = n - 1;
    int left = 0, right = n - 1;
    int currentNum = 1;
    
    while (top <= bottom && left <= right) {
        // 1. Traverse from left to right along the top row
        for (int i = left; i <= right; i++) {
            matrix[top][i] = currentNum++;
        }
        top++;
        
        // 2. Traverse from top to bottom along the right column
        for (int i = top; i <= bottom; i++) {
            matrix[i][right] = currentNum++;
        }
        right--;
        
        // 3. Traverse from right to left along the bottom row
        if (top <= bottom) {
            for (int i = right; i >= left; i--) {
                matrix[bottom][i] = currentNum++;
            }
            bottom--;
        }
        
        // 4. Traverse from bottom to top along the left column
        if (left <= right) {
            for (int i = bottom; i >= top; i--) {
                matrix[i][left] = currentNum++;
            }
            left++;
        }
    }
    
    return matrix;
}