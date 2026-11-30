class Solution:
    def reverseKGroup(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        def get_length(curr):
            length = 0
            while curr:
                length += 1
                curr = curr.next
            return length

        n = get_length(head)
        dummy = ListNode(0, head)
        prev_group_end = dummy
        
        curr = head
        for _ in range(n // k):
            prev = None
            group_head = curr
            for _ in range(k):
                nxt = curr.next
                curr.next = prev
                prev = curr
                curr = nxt
            
            prev_group_end.next = prev
            group_head.next = curr
            prev_group_end = group_head
            
        return dummy.next