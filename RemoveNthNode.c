
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */

struct ListNode* removeNthFromEnd(struct ListNode* head, int n)
{
    struct ListNode dummy;

    dummy.val = 0;
    dummy.next = head;

    struct ListNode *fast = &dummy;
    struct ListNode *slow = &dummy;

    // Step 1: Move fast pointer n+1 steps ahead
    for(int i = 0; i <= n; i++)
    {
        fast = fast->next;
    }

    // Step 2: Move both pointers together
    while(fast != NULL)
    {
        fast = fast->next;
        slow = slow->next;
    }

    // Step 3: Remove the Nth node
    struct ListNode *temp = slow->next;

    slow->next = temp->next;

    // Step 4: Free removed node
    free(temp);

    return dummy.next;
}
