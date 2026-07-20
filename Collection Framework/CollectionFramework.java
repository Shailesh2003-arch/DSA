import java.util.*;

public class CollectionFramework {

    public static void main(String[] args) {
        // Creating a reference of Collection Interface...
        Collection<Integer> c = new ArrayList<>();
        c.add(2);
        c.add(3);
        c.add(4);

        // System.out.println("Size of the container is : " + c.size());
        // System.out.println("Is the container empty : " + c.isEmpty()); // Tells if
        // the collection is empty or not.
        // This isEmpty() is optimised for many different data structure.
        // System.out.println("This collection contains the value 3 ? : " +
        // c.contains(4));

        // Also note that, we have iterate() from Iterator.

        // Object toArray() --> This takes your collection and give you its object's
        // array
        // format.

        // Object[] obj = c.toArray();
        // for (Object o : obj) {
        // System.out.println(o);
        // }

        // T[] toArray(T[] a) gives you the array of required type (Generic)
        // Integer[] arr = c.toArray(new Integer[0]);
        // for (Integer i : arr) {
        // System.out.println(i);
        // }

        // boolean addAll(Collection<? extends E> c) this method is used to add bulk
        // element.

        c.addAll(List.of(6, 7, 8, 9, 10));
        System.out.println(c);

        // clear(); --> clears all the element from any collection.

        // Now from here we start List Interface.

        // -----------------
        // Iterable
        // -----------------

        // -----------------
        // Collection
        // -----------------

        // -----------------
        // List
        // -----------------

        // -----------------
        // ArrayList, LinkedList, Vector and Stack.
        // -----------------

        // List Interface extends SequencedCollection...
        // It includes methods such as -> addFirst(), addLast(), removeFirst(),
        // removeLast(), getFirst(), getLast()

        List<Integer> ls = new ArrayList<>();
        ls.addFirst(2);
        // System.out.println(ls.getFirst());

        // List Interface specific
        // 1. get(int index)
        // 2. set(int index, E value)
        // 3. add(int index, E value)
        // 4. addAll(index, Collection<? extends E>)
        // 5. remove(int index);
        // 6. indexOf(Object O);
        // 7. lastIndexOf(Object O);

        int index = ls.indexOf(2);
        // System.out.println("Index of 4 is : " + index);

        List<Integer> l = List.of(1, 2, 3, 4, 5, 6, 7, 8);
        // System.out.println(l);
        // l.add(9);

        List<Integer> copyOfList = List.copyOf(l);
        // System.out.println("Copied List is : " + copyOfList);

        // Now lets see something very ArrayList specific.

        List<Integer> arrayList = new ArrayList<>();
        // System.out.println("Size after declaring an array list: " +
        // arrayList.size());

        arrayList.add(2);
        // System.out.println("After adding the first element, the capacity is : " +
        // arrayList.size());

        List<Integer> initialisedArrayList = new ArrayList<>(12);
        System.out.println(initialisedArrayList.size());
        System.out.println(initialisedArrayList.add(2));
        System.out.println(initialisedArrayList.size());

        // Then we have list specific method that is --> 1. ensureCapacity 2.
        // trimToSize()

        // Now from here we start off with LinkedList...

        // Always remember that --> LinkedList is implemented using Doubly
        // linked-list...

        List<Integer> linkedList = new LinkedList<>();
        linkedList.add(2);
        linkedList.get(0);

        // Okay again remember that - LinkedList maintains two pointers internally.
        // 1. First
        // 2. Last
        // Now the First pointer points to the head of LinkedList
        // Last Pointer points to the last of the LinkedList.
        // And also remember that - to optimise the search, the linked-list never always
        // starts off with
        // searching for an element present on a specific index you mentioned from first
        // pointer, it checks if the index required is greater than the actual size of
        // the linkedList or its lower.

        // Also remember that - we can implement the stack and queue datastructure using
        // LinkedList and ArrayList.
        // As we have special methods for implementing those datastructures.

        // We dont have Stack --> as we have a special class ArrayDequeue which
        // implements both - stack and queue.

        // --------------------------- SET & HASHMAP
        // ---------------------------------------

        // -- Set provides and promise you a contract of.
        // 1. Duplicates not allowed.
        // 2. Constant time access.

        Set<String> st = new HashSet<>();
        st.add("Mannu");
        st.add("Shaill");
        // System.out.println(st.contains("Mannu"));

        Map<Integer, String> mp = new HashMap<>();
        mp.put(1, "Mannu");
        mp.put(2, "Shaill");
        mp.put(3, "Arnav");

        System.out.println("Map contains Mannu : " + mp.containsValue("Mannu"));
        String result = mp.get(1);
        System.out.println("Value extracted from map : " + result);
    }

}
