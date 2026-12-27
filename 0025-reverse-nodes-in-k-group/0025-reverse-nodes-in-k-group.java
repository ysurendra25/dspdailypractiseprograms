import java.util.ArrayList;

class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        ArrayList<Integer> a1 = new ArrayList<>();

        // Step 1: Store values
        ListNode current = head;

        while (current != null) {
            a1.add(current.val);
            current = current.next;
        }

        // Step 2: Reverse complete groups
        for (int i = 0; i + k <= a1.size(); i += k) {
            reverse(i, i + k - 1, a1);
        }

        // Step 3: Put reversed values back
        current = head;
        int index = 0;

        while (current != null) {
            current.val = a1.get(index);
            index++;
            current = current.next;
        }

        return head;
    }

    public void reverse(int start, int end, ArrayList<Integer> a1) {

        while (start < end) {

            int temp = a1.get(start);

            a1.set(start, a1.get(end));
            a1.set(end, temp);

            start++;
            end--;
        }
    }
}