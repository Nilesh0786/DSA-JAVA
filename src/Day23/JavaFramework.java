package Day23;

import java.sql.SQLOutput;
import java.util.*;

import static java.lang.System.out;
import static java.lang.System.setErr;

public class JavaFramework {
    static void main() {


        // lIST orrcollection -<interface

        // ArrayList-> concrete class
        ArrayList<Integer> list = new ArrayList<>();

        // add
        list.add(10);
        list.add(20);
        list.add(30);
        out.println("List" + list);
        list.add(40);
        out.println("List" + list);

        //remove
        list.remove(0);
        out.println(list);

        // second list
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(50);
        list2.add(60);

        list.addAll(list2);
        out.println(list);
        list.removeAll(list2);
        out.println(list);

          out.println(list.size());
          out.println("printing list2: " + list2);
          list2.clear();
          out.println(list2.size());

          // I want to traverse list using iterator
        Iterator<Integer>  iterator = list.iterator();
        while (iterator.hasNext()){
            out.println("Element: "+ iterator.next());

        }
    List<Integer> list3 = new ArrayList<>();
        list3.add(11);
        list3.add(12);
        list3.add(13);
        System.out.println(list3.get(2));
        System.out.println("Befrore set"+list3);
        list3.set(0,100);
        System.out.println("After set"+list3);

        // change to Array
      Object[] arr =  list3.toArray();
      for(Object obj:arr){
          System.out.println(obj );
      }
      // contains if list contains return (true) else(false)

        System.out.println(list3.contains(100));
      list.addAll(list2);
        list.addAll(list3);
        out.println("Printing Entire List: "+ list);

        // sorting of list
        Collections.sort(list);
        System.out.println("Printing Entire List: "+list);
        // creating shallow copy of list
        ArrayList<Integer> newlist =( ArrayList<Integer> )list.clone();
        out.println("printing clone of entire list: "+newlist);
        // esurecapicity
        ArrayList<Integer> Marks =new  ArrayList<>();
        Marks.ensureCapacity(100);
        // Cheacking list is empty or not ;
        System .out.println(Marks.isEmpty());
        System .out.println(list.isEmpty());
        // To get the index no
        System.out.println(list.indexOf(100));

        // Now creating link list in java
        LinkedList<Integer> linkedlist = new LinkedList<>();
        linkedlist.add(5);
        linkedlist.add(10);
        linkedlist.add(20);
        linkedlist.add(30);
        out.println("LinkedList" + linkedlist);
        linkedlist.add(40);
        out.println("LinkedList" + linkedlist);
        // create Sstring link list
        LinkedList<String> llStr = new LinkedList<>();
        llStr.add("Nilesh");
        System.out.println(llStr);
        System.out.println(linkedlist.lastIndexOf(40));
        System.out.println(linkedlist.get(3));
        linkedlist.addFirst(1);
        linkedlist.addLast(10);

        System.out.println(linkedlist);
        linkedlist.removeFirst();
        linkedlist.removeLast();
        System.out.println(linkedlist);
        System.out.println(linkedlist.getFirst());
        System.out.println(linkedlist.getLast()) ;

        // peek
        System.out.println(linkedlist.peek()) ;
        // poll retrun and remove first value
        System.out.println(linkedlist.poll()) ;
        System.out.println(linkedlist);


        // Stack impletation in JAVA
        Stack<Integer> stacks= new Stack<>();
        // Special methods for  stack push pop  peek search empty.

         stacks.push(10);
        stacks.push(20);
        stacks.push(30);
        System.out.println(stacks);
        stacks.pop();
        System.out.println(stacks);
        out.println(stacks.peek());

        System.out.println(stacks.search(20));
//    Collection<Integer> collection =  new ArrayList<>();

    }
}