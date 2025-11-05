//1. Count the Number of Digits in a Number
//• Write a recursive function that takes an integer as input and returns the total number of digits.
//Example: Input: 12345 -> Output: 5

public class DigitCounter {
    // Recursive function to count the number of digits
    public static int countDigits(int n) {
        // Handle negative no
        n = Math.abs(n);
        // Base case: single digit no (including 0)
        if (n < 10) {
            return 1;
        }
        // Recursive case- more than one digit
        return 1 + countDigits(n / 10);
    }

    public static void main(String[] args) {
        System.out.println(countDigits(12345));  // Output: 5
        System.out.println(countDigits(-1723));  // Output: 4
        System.out.println(countDigits(0));      // Output: 1
    }
}
///////////


//2. Find the Maximum Element in an Array using Recursion
//• Write a recursive function to find and return the maximum element from a given array.
//Example: Input: [2, 5, 1, 8, 3] -> Output: 8

public class ArrayMaxElementFinder {
    // Helper recursive function
    public static int findMaxElement(int[] arr, int left, int right) {
        // Base case: single element
        if (left == right) {
            return arr[left];
        }
        // Recursive case: break array into two halves
        int mid = (left + right) / 2;
        int maxLeft = findMaxElement(arr, left, mid);
        int maxRight = findMaxElement(arr, mid + 1, right);
        return Math.max(maxLeft, maxRight);
    }

    public static int findMaxElement(int[] arr) {
        return findMaxElement(arr, 0, arr.length - 1);
    }

    public static void main(String[] args) {
        int[] array = {2, 5, 1, 8, 3};
        System.out.println(findMaxElement(array)); // Output: 8
    }
}

//////////


//3. Check if an Array is Sorted (Strictly Increasing) using Recursion
//• Example: Input: [1, 2, 3, 4, 5] -> Output: True

public class ArraySortedChecker {
    public static boolean isSorted(int[] arr) {
        return isSorted(arr, 0);
    }

    private static boolean isSorted(int[] arr, int index) {
        // Base case: If index reaches the last element, array is sorted
        if (index >= arr.length - 1) {
            return true;
        }
        // Check current and next element for strictly increasing order
        if (arr[index] >= arr[index + 1]) {
            return false;
        }
        // Recursive call for next index
        return isSorted(arr, index + 1);
    }

    public static void main(String[] args) {
        int[] array1 = {1, 2, 3, 4, 5};
        int[] array2 = {1, 3, 2, 4, 5};
        System.out.println(isSorted(array1)); // true
        System.out.println(isSorted(array2)); // false
    }
}

/////////////


//4. Check if a String contains only Digits using Recursion
//• Example: Input: '12345' -> Output: True


public class DigitStringChecker {

    public static boolean onlyDigits(String s) {
        // Base case: empty string
        if (s.isEmpty()) {
            return true;
        }
        // Check first character
        if (!Character.isDigit(s.charAt(0))) {
            return false;
        }
        // Recursive call on the remainder of the string
        return onlyDigits(s.substring(1));
    }

    public static void main(String[] args) {
        System.out.println(onlyDigits("12345"));  // true
        System.out.println(onlyDigits("123a5"));  // false
        System.out.println(onlyDigits(""));       // true (empty string)
    }
}

//////////


//5. Count the Number of Zeros in a Number using Recursion
//• Example: Input: 102030 -> Output: 3

public class ZeroCounter {

    public static int countZeros(int num) {
        // Handle negative numbers
        num = Math.abs(num);

        // Base cases
        if (num == 0) {
            return 1;  // Zero itself has 1 zero digit
        }
        if (num < 10) {
            return 0;  // A single non-zero digit number has no zeros
        }

        // Recursive case: check last digit and recurse for remaining number
        int lastDigit = num % 10;
        int countInRest = countZeros(num / 10);
        if (lastDigit == 0) {
            return 1 + countInRest;
        } else {
            return countInRest;
        }
    }

    public static void main(String[] args) {
        System.out.println(countZeros(102030)); // Output: 3
        System.out.println(countZeros(0));       // Output: 1
        System.out.println(countZeros(12345));   // Output: 0
        System.out.println(countZeros(-10020));  // Output: 3
    }
}

//////////////


//6. Convert a Decimal Number to Binary using Recursion
//• Example: Input: 10 -> Output: 1010

public class DecimalToBinaryConverter {

    public static String decimalToBinary(int n) {
        // Base case
        if (n == 0) {
            return "0";
        }
        // Recursive helper to build the binary string (handles n > 0)
        return decimalToBinaryHelper(n);
    }

    private static String decimalToBinaryHelper(int n) {
        if (n == 0) {
            return "";
        }
        return decimalToBinaryHelper(n / 2) + (n % 2);
    }

    public static void main(String[] args) {
        int num = 10;
        System.out.println(decimalToBinary(num)); // Output: 1010

        System.out.println(decimalToBinary(0));   // Output: 0
        System.out.println(decimalToBinary(31));  // Output: 11111
        System.out.println(decimalToBinary(255)); // Output: 11111111
    }
}

//////////////


//7. Reverse the Digits of a Number using Recursion
//• Example: Input: 1234 -> Output: 4321


public class NumberReverser {
    
    // Utility function to count digits in the number
    private static int countDigits(int n) {
        if (n == 0) return 0;
        return 1 + countDigits(n / 10);
    }
    
    // Main recursive function to reverse the number
    public static int reverseNumber(int num, int digitCount) {
        // Base case: one digit number
        if (num < 10) {
            return num;
        }
        // Recursive call for rest of the number
        int lastDigit = num % 10;
        return lastDigit * (int)Math.pow(10, digitCount - 1) + reverseNumber(num / 10, digitCount - 1);
    }
    
    public static void main(String[] args) {
        int number = 1234;
        int digits = countDigits(number);
        int reversed = reverseNumber(number, digits);
        System.out.println("Reversed number: " + reversed); // Output: 4321
    }
}

////////////////


//8. Reverse a Linked List using recursion

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LinkedListReverser {

    public static Node reverseList(Node head) {
        // Base case: empty list or single node list
        if (head == null || head.next == null) {
            return head;
        }

        // Reverse the rest of the list
        Node newHead = reverseList(head.next);

        // Make next node's next node point to current node (head)
        head.next.next = head;

        // Disconnect current node from next node
        head.next = null;

        // Return new head of reversed list
        return newHead;
    }

    // Helper method to print the linked list
    public static void printList(Node head) {
        Node cur = head;
        while (cur != null) {
            System.out.print(cur.data + " ");
            cur = cur.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Create linked list 1->2->3->4->5
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        System
////////////////
/// 

//9. Reverse an Array using recursion

public class ArrayReverser {
    
    public static void reverseArray(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }
        // Swap elements
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        // Recursive call for inner sub-array
        reverseArray(arr, start + 1, end - 1);
    }
    
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        
        System.out.print("Original array: ");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();

        reverseArray(array, 0, array.length - 1);
        
        System.out.print("Reversed array: ");
        for (int num : array) {
            System.out.print(num + " ");
        }
    }
}
//////////////
/// 


//10. Merge Two Sorted Lists using recursion

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class SortedListMerger {

    public static Node mergeSortedLists(Node l1, Node l2) {
        // Base cases
        if (l1 == null)
            return l2;
        if (l2 == null)
            return l1;
        
        // Recursive merging
        if (l1.data <= l2.data) {
            l1.next = mergeSortedLists(l1.next, l2);
            return l1;
        } else {
            l2.next = mergeSortedLists(l1, l2.next);
            return l2;
        }
    }

    // Helper function to print the list
    public static void printList(Node head) {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // List 1: 1 -> 3 -> 5
        Node l1 = new Node(1);
        l1.next = new Node(3);
        l1.next.next = new Node(5);

        // List 2: 2 -> 4 -> 6
        Node l2 = new Node(2);
        l2.next = new Node(4);
        l2.next.next = new Node(6);

        Node mergedHead = mergeSortedLists(l1, l2);
        printList(mergedHead); // Output: 1 2 3 4 5 6 
    }
}
//////////////////////////////////////////////////////////////////////////////////////////