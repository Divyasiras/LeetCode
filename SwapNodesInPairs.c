
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */

struct ListNode* swapPairs(struct ListNode* head)
{
    // Step 1: Create a dummy node
    struct ListNode dummy;
    dummy.next = head;

    struct ListNode *prev = &dummy;

    // Step 2: Traverse the linked list in pairs
    while(prev->next != NULL && prev->next->next != NULL)
    {
        // Step 3: Select two adjacent nodes
        struct ListNode *first = prev->next;
        struct ListNode *second = first->next;

        // Step 4: Swap the nodes by changing links
        first->next = second->next;
        second->next = first;
        prev->next = second;

        // Step 5: Move prev to the next pair
        prev = first;
    }

    // Step 6: Return the updated head
    return dummy.next;
}
