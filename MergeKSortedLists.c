
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */

struct ListNode* mergeTwoLists(struct ListNode* list1,
                               struct ListNode* list2)
{
    struct ListNode dummy;
    struct ListNode *tail = &dummy;

    dummy.next = NULL;

    while(list1 != NULL && list2 != NULL)
    {
        if(list1->val <= list2->val)
        {
            tail->next = list1;
            list1 = list1->next;
        }
        else
        {
            tail->next = list2;
            list2 = list2->next;
        }

        tail = tail->next;
    }

    if(list1 != NULL)
    {
        tail->next = list1;
    }
    else
    {
        tail->next = list2;
    }

    return dummy.next;
}

struct ListNode* mergeKLists(struct ListNode** lists, int listsSize)
{
    // Step 1: Check empty list array
    if(listsSize == 0)
    {
        return NULL;
    }

    // Step 2: Merge lists using Divide and Conquer
    int interval = 1;

    while(interval < listsSize)
    {
        for(int i = 0; i + interval < listsSize; i += interval * 2)
        {
            lists[i] = mergeTwoLists(lists[i], lists[i + interval]);
        }

        interval *= 2;
    }

    // Step 3: Return merged sorted list
    return lists[0];
}
