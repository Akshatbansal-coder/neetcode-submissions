class Solution {
 
public static int gcd(int a, int b) {
    if (b == 0) {
        return a;
    }
    return gcd(b, a % b);
}

    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode curr=head;
        
        while(curr.next!=null){

            ListNode m = new ListNode();
            ListNode n =new ListNode();
            int a = curr.val;
            int b=curr.next.val;

            ListNode x = new ListNode();

            x.val=gcd(a,b);

            n=curr.next;
            m=curr;
            curr.next=x;
            x.next=n;
            curr=n;


            



        }

        return head;
    }
}