package com.datastructure.linkedlist.mergekSortedLists;

import java.util.PriorityQueue;

public class MergeKSortedLists {

    public ListNode mergeSortedLists(ListNode[] linkedLists) {

        if (linkedLists == null || linkedLists.length == 0) {
            return null;
        }
        
        //{1,4,5} {1,3,4} {2,6}

        PriorityQueue<ListNode> minimumHeap =   //This loop visits each linked list.
                new PriorityQueue<>((firstNode, secondNode) ->
                        firstNode.value - secondNode.value);

        for (ListNode currentNode : linkedLists) {

            if (currentNode != null) {
                minimumHeap.offer(currentNode);
            }
        }

        ListNode dummyHead = new ListNode(-1);  //-1->1 ->1->2
        ListNode currentResultNode = dummyHead;

        while (!minimumHeap.isEmpty()) {                // 1 1 2

            ListNode smallestNode = minimumHeap.poll();
                                                          //1 2 4
            currentResultNode.next = smallestNode;
            currentResultNode = currentResultNode.next;   //2 4 6
                                                          //4 6 
            if (smallestNode.next != null) {
                minimumHeap.offer(smallestNode.next);
            }
        }

        return dummyHead.next;
    }
}