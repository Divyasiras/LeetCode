
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

void generate(char *digits, int index, int length,
              char *buffer, char **result, int *returnSize)
{
    char *mapping[] = {
        "", "", "abc", "def", "ghi",
        "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    // Step 1: Check if combination is complete
    if(index == length)
    {
        result[*returnSize] = (char *)malloc((length + 1) * sizeof(char));

        strcpy(result[*returnSize], buffer);

        (*returnSize)++;
        return;
    }

    // Step 2: Get letters for current digit
    char *letters = mapping[digits[index] - '0'];

    // Step 3: Generate all possible combinations
    for(int i = 0; letters[i] != '\0'; i++)
    {
        buffer[index] = letters[i];

        generate(digits, index + 1, length,
                 buffer, result, returnSize);
    }
}

char** letterCombinations(char* digits, int* returnSize)
{
    *returnSize = 0;

    if(digits == NULL || digits[0] == '\0')
    {
        return NULL;
    }

    int length = strlen(digits);
    int capacity = 1;

    // Step 1: Calculate total possible combinations
    char *mapping[] = {
        "", "", "abc", "def", "ghi",
        "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    for(int i = 0; i < length; i++)
    {
        capacity = capacity * strlen(mapping[digits[i] - '0']);
    }

    // Step 2: Allocate memory for result
    char **result = (char **)malloc(capacity * sizeof(char *));

    char *buffer = (char *)malloc((length + 1) * sizeof(char));
    buffer[length] = '\0';

    // Step 3: Generate letter combinations
    generate(digits, 0, length, buffer, result, returnSize);

    // Step 4: Free temporary buffer
    free(buffer);

    return result;
}
