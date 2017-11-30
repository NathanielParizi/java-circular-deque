# Design Circular Deque in Java

A circular deque supports insertion and deletion at either end of a fixed-size array. The front index points to the first element. The rear insertion index points one slot beyond the last element. Both wrap at the array boundaries. A separate count distinguishes full and empty states when the indices coincide, so all slots are usable.

With capacity three, append 20, prepend 10, then append 30. Prepending 5 now fails because the deque is full. Removing 30 from the rear frees a slot. Prepending 5 then gives the logical order 5, 10, 20 without shifting any elements.

## Operations and Big O complexity

| Operations | Behavior | Worst-case time |
| --- | --- | --- |
| insertFront, insertLast | Insert at the chosen end, returning false if full | O(1) |
| deleteFront, deleteLast | Remove from the chosen end, returning false if empty | O(1) |
| getFront, getRear | Read the chosen end, returning -1 if empty | O(1) |
| isEmpty, isFull | Check the element count | O(1) |

Construction takes O(k) time and O(k) space for positive capacity k. Each subsequent operation uses O(1) additional space. The deque accepts any integer. Use isEmpty to distinguish a stored -1 from an empty result.

## Run

```sh
javac MyCircularDeque.java
java MyCircularDeque
```

Expected output

```text
false
5
20
```
