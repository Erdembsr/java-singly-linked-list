package sll;

public class SllDemo {

    public static void main(String[] args) {
        Node list1 = LibSLL.generator(new long[] {1, 2, 3});
        Node list2 = LibSLL.generator(new long[] {1, 2, 3});
        Node list3 = LibSLL.generator(new long[] {1, 2, 4});
        Node list4 = LibSLL.generator(new long[] {1, 2});

        LibSLL.printList(list1);
        System.out.println(LibSLL.canonical(list1));

        System.out.println("Equal to {1,2,3}: " + LibSLL.isEqualList(list1, list2));
        System.out.println("Equal to {1,2,4}: " + LibSLL.isEqualList(list1, list3));
        System.out.println("Equal to {1,2}:   " + LibSLL.isEqualList(list1, list4));
    }
}
