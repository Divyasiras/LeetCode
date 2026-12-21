
#include <stdbool.h>
#include <string.h>
#include <stdlib.h>

bool isValid(char* s)
{
    int length = strlen(s);

    char *stack = (char *)malloc(length * sizeof(char));

    int top = -1;

    // Step 1: Traverse the string
    for(int i = 0; i < length; i++)
    {
        // Step 2: Push opening brackets into stack
        if(s[i] == '(' || s[i] == '{' || s[i] == '[')
        {
            stack[++top] = s[i];
        }
        else
        {
            // Step 3: Check for unmatched closing brackets
            if(top == -1)
            {
                free(stack);
                return false;
            }

            char ch = stack[top--];

            // Step 4: Check matching brackets
            if((s[i] == ')' && ch != '(') ||
               (s[i] == '}' && ch != '{') ||
               (s[i] == ']' && ch != '['))
            {
                free(stack);
                return false;
            }
        }
    }

    // Step 5: Check whether stack is empty
    bool result = (top == -1);

    free(stack);

    return result;
}
