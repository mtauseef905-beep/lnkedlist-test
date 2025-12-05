package fodor;

public class LinkedListTest {

    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        //my tests
        System.out.println("===== TEST: add(element) =====");
        list.add(3);
        list.add(2);
        list.add(1);
        System.out.println("Expected List: 1 -> 2 -> 3");
        System.out.println("Actual List:   " + list);

        System.out.println("\n===== TEST: reverse() =====");
        list.reverse();
        System.out.println("Expected: 3 -> 2 -> 1");
        System.out.println("Actual:   " + list);

        System.out.println("\n===== TEST: reverse() again =====");
        list.reverse();
        System.out.println("Expected: 1 -> 2 -> 3");
        System.out.println("Actual:   " + list);


        //original

        System.out.println("\n===== TEST: add(index, element) =====");
        list.add(3, 4);  // add at end
        list.add(2, 99); // insert in middle
        System.out.println("Expected List: 1 -> 2 -> 99 -> 3 -> 4");
        System.out.println("Actual List:   " + list);
        System.out.println("Size: " + list.size());

        System.out.println("\n===== TEST: contains =====");
        System.out.println("Contains 99? " + list.contains(99)); // true
        System.out.println("Contains 123? " + list.contains(123)); // false

        System.out.println("\n===== TEST: get =====");
        System.out.println("get(0): " + list.get(0)); // 1
        System.out.println("get(2): " + list.get(2)); // 99
        System.out.println("get(4): " + list.get(4)); // 4
        System.out.println("get(5): " + list.get(5)); // null

        System.out.println("\n===== TEST: remove(index) =====");
        int removed = list.remove(2);
        System.out.println("Removed index 2");
        System.out.println("Expected Return: 99");
        System.out.println("Actual Return:   " + removed);
        System.out.println("Expected List: 1 -> 2 -> 3 -> 4");
        System.out.println("Actual List:     " + list);
        System.out.println("Size: " + list.size());

        removed = list.remove(0);
        System.out.println("\nRemoved head");
        System.out.println("Expected Return: 1");
        System.out.println("Actual Return:   " + removed);
        System.out.println("Expected List: 2 -> 3 -> 4");
        System.out.println("Actual List:     " + list);

        removed = list.remove(list.size() - 1);
        System.out.println("\nRemoved tail");
        System.out.println("Expected Return: 4");
        System.out.println("Actual Return:   " + removed);
        System.out.println("Expected List: 2 -> 3");
        System.out.println("Actual List:     " + list);

        System.out.println("\n===== TEST: remove(element) =====");
        boolean exists = list.remove((Integer) 3);
        System.out.println("\nUsed remove(3)");
        System.out.println("Expected Return: true");
        System.out.println("Actual Return:   " + exists);
        System.out.println("Expected List: 2");
        System.out.println("Actual List:     " + list);

        exists = list.remove((Integer) 123);
        System.out.println("\nUsed remove(123)");
        System.out.println("Expected Return: false");
        System.out.println("Actual Return:   " + exists);

        System.out.println("\n===== TEST: toString on single-element list =====");
        System.out.println("Expected List: 2");
        System.out.println("Actual List:   " + list);

        System.out.println("\n===== TEST: toString on empty list =====");
        list.remove(0); // remove last element
        System.out.println("Expected List: ");
        System.out.println("Actual List: " + list);

        //performance test
        LinkedList<String> strList = new LinkedList<>();
        System.out.println("\nCreating LinkedList with 1,000,000 objects...");
        for (int i = 0; i < 1000000; i++) {
            strList.add("Hello World");
        }
        System.out.println("List created!");

        System.out.println("\nRemoving tail...");
        strList.remove(strList.size() - 1);
        System.out.println("Tail removed!");
    }
}
