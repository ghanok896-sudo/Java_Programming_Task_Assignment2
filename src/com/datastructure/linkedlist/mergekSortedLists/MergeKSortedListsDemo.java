package com.datastructure.linkedlist.mergekSortedLists;

public class MergeKSortedListsDemo {

    public static void main(String[] args) {

        ListNode[] linkedLists = new ListNode[3];

        linkedLists[0] = createLinkedList(new int[]{1, 4, 5});
        linkedLists[1] = createLinkedList(new int[]{1, 3, 4});
        linkedLists[2] = createLinkedList(new int[]{2, 6});

        MergeKSortedLists mergeOperation = new MergeKSortedLists();

        ListNode mergedLinkedList =
                mergeOperation.mergeSortedLists(linkedLists);

        displayLinkedList(mergedLinkedList);
    }

    public static ListNode createLinkedList(int[] values) {

        ListNode dummyHead = new ListNode(0);

        ListNode currentNode = dummyHead;

        for (int value : values) {

            currentNode.next = new ListNode(value);

            currentNode = currentNode.next;
        }

        return dummyHead.next;
    }

    public static void displayLinkedList(ListNode headNode) {

        ListNode currentNode = headNode;

        while (currentNode != null) {

            System.out.print(currentNode.value);

            if (currentNode.next != null) {
                System.out.print(" -> ");
            }

            currentNode = currentNode.next;
        }

        System.out.println();
    }
}