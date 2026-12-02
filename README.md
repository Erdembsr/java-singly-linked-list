# Singly Linked List Utilities (Java)

A small Java project with common helper methods for singly linked lists (SLL).

## Project structure

- `Node`: SLL node holding a `long` value
- `LibSLL`: helper methods
  - `generator(long[])`: builds a list from an array
  - `printList(Node)`: prints the nodes
  - `canonical(Node)`: canonical string, e.g. `h>[1]>[2]>null`
  - `isEqualList(Node, Node)`: compares two lists by content
- `SllDemo`: small demo

## Run

```
javac -d out src/sll/*.java
java -cp out sll.SllDemo
```

Expected output:

```
[Node data=1][Node data=2][Node data=3]
h>[1]>[2]>[3]>null
Equal to {1,2,3}: true
Equal to {1,2,4}: false
Equal to {1,2}:   false
```
