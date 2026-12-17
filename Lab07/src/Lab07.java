import java.util.Iterator;
import java.util.Set;

public class Lab07 {

    public static void main(String[] args) {
        MySet<Integer> s = new MySet<>();

        System.out.println("isEmpty: " + s.isEmpty());      // true
        System.out.println("size: " + s.size());            // 0

        System.out.println("add 1: " + s.add(1));           // true
        System.out.println("add 2: " + s.add(2));           // true
        System.out.println("add 3: " + s.add(3));           // true
        System.out.println("add 1 again: " + s.add(1));     // false (duplicate)
        System.out.println("set: " + s);                    // [1, 2, 3]
        System.out.println("size: " + s.size());            // 3

        System.out.println("contains 2: " + s.contains(2)); // true
        System.out.println("contains 9: " + s.contains(9)); // false

        System.out.println("remove 2: " + s.remove(2));     // true
        System.out.println("remove 2 again: " + s.remove(2)); // false
        System.out.println("set: " + s);                    // [1, 3]

        System.out.print("iterator: ");
        Iterator<Integer> it = s.iterator();
        while(it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();                               // 1 3

        Set<Integer> other = new MySet<>();
        other.add(3);
        other.add(4);
        other.add(5);
        System.out.println("other: " + other);              // [3, 4, 5]

        System.out.println("containsAll(other): " + s.containsAll(other)); // false
        System.out.println("addAll(other): " + s.addAll(other));           // true
        System.out.println("addAll(other) again: " + s.addAll(other));     // false
        System.out.println("set: " + s);                    // [1, 3, 4, 5]
        System.out.println("containsAll(other): " + s.containsAll(other)); // true

        Set<Integer> keep = new MySet<>();
        keep.add(1);
        keep.add(3);
        System.out.println("retainAll({1,3}): " + s.retainAll(keep));       // true
        System.out.println("retainAll({1,3}) again: " + s.retainAll(keep)); // false
        System.out.println("set: "+s.toString());                    // [1, 3]

        System.out.println("removeAll({1,3}): " + s.removeAll(keep));       // true
        System.out.println("set: " + s);                    // []
        System.out.println("isEmpty: " + s.isEmpty());      // true

        s.add(10);
        s.add(20);
        System.out.println("before clear: " + s);           // [20, 10] (order may vary)
        s.clear();
        System.out.println("after clear: " + s + " size=" + s.size()); // [] size=0

        Set<String> words = new MySet<>();
        words.add("apple");
        words.add("banana");
        words.add("apple");
        System.out.println("words: "+words.toString()+" size="+words.size());

    }
}
