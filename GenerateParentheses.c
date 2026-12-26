
#include <stdio.h>
#include <stdlib.h>
#include <string.h> 

void generate(char **result, char *buffer, int index,
              int open, int close, int n, int *returnSize)
{
    // Step 1: Check if combination is complete
    if(index == 2 * n)
    {
        buffer[index] = '\0';

        result[*returnSize] = (char *)malloc((2 * n + 1) * sizeof(char));

        strcpy(result[*returnSize], buffer);

        (*returnSize)++;
        return;
    }

    // Step 2: Add opening bracket
    if(open < n)
    {
        buffer[index] = '(';

        generate(result, buffer, index + 1,
                 open + 1, close, n, returnSize);
    }

    // Step 3: Add closing bracket
    if(close < open)
    {
        buffer[index] = ')';

        generate(result, buffer, index + 1,
                 open, close + 1, n, returnSize);
    }
}

char** generateParenthesis(int n, int* returnSize)
{
    *returnSize = 0;

    // Step 1: Calculate maximum combinations
    int capacity = 1;

    for(int i = 0; i < n; i++)
    {
        capacity = capacity * 2 * (2 * i + 1) / (i + 2);
    }

    // Step 2: Allocate memory
    char **result = (char **)malloc(capacity * sizeof(char *));

    char *buffer = (char *)malloc((2 * n + 1) * sizeof(char));

    // Step 3: Generate valid parentheses
    generate(result, buffer, 0, 0, 0, n, returnSize);

    // Step 4: Free temporary memory
    free(buffer);

    return result;
}
