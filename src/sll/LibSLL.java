package sll;

/**
 * Common utilities for singly linked lists.
 */
public class LibSLL {

    /**
     * Given an array, generates a SLL.
     *
     * @param arr the values of the list, in order
     * @return the head of the new list, or null if the array is null or empty
     */
    public static Node generator(long[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        Node list = new Node(arr[0]);
        Node previous;
        Node current = list;
        for (int i = 1; i < arr.length; i++) {
            previous = current;
            current = new Node(arr[i]);
            previous.next = current;
        }
        return list;
    }

    /**
     * Prints the nodes of a SLL.
     *
     * @param list the head of the list
     */
    public static void printList(Node list) {
        Node current = list;
        while (current != null) {
            System.out.print(current);
            current = current.next;
        }
        System.out.println();
    }

    /**
     * Canonical representation of a SLL, e.g. h>[1]>[2]>null
     *
     * @param list the head of the list
     * @return the canonical string
     */
    public static String canonical(Node list) {
        StringBuilder sb = new StringBuilder();
        sb.append("h");
        Node current = list;
        while (current != null) {
            sb.append(">" + Node.canonical(current));
            current = current.next;
        }
        sb.append(">null");
        return sb.toString();
    }

    /**
     * Checks if two linked lists are equal in content. Two lists are equal if
     * they have the same number of nodes and corresponding nodes have the same
     * data values.
     *
     * @param list1 the head of the first linked list
     * @param list2 the head of the second linked list
     * @return true if the lists are equal in content, false otherwise
     */
    public static boolean isEqualList(Node list1, Node list2) {
        Node current1 = list1;
        Node current2 = list2;

        // traverse both lists simultaneously
        while (current1 != null && current2 != null) {
            if (current1.data != current2.data) {
                return false;
            }
            current1 = current1.next;
            current2 = current2.next;
        }

        // both should be null if the lengths are equal
        return current1 == null && current2 == null;
    }
}
