package Day24;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class HashSetBasics {
    static void main(String[] args) {
       HashSet<Student> set = new HashSet<>();
       Student  s1 = new Student(2,"Nilesh");
        Student s2 = new Student(2,"Nilesh");
        Student s3 = new Student(2,"Nilesh");
        set.add(s1);
        set.add(s2);
        set.add(s3);
        System.out.println(set);
//        Set<Integer>set1= new HashSet<>();
//        Set<Integer>set2= new HashSet<>();
//        set1.add(1);
//        set1.add(2);
//        set1.add(3);
//        set1.add(4);
//
//
//        set2.add(3);
//        set2.add(4);
//        set2.add(5);
//        set2.add(6);
//        System.out.println(set1);
//        set1.retainAll(set2);
//        System.out.println(set1);
//        System.out.println(set2);
//
//
//        System.out.println(set2.containsAll(set1));
//        System.out.println(set1.containsAll(set2));
//
   //****** Hashset -> Time complexity O(1)
//        Set<Integer>st= new HashSet<>();
//        st.add(10);
//        st.add(10);st.add(10);
//        st.add(30);
//        st.add(30);
//        st.add(20);
//        st.add(20);
//        System.out.println(st);

//*********** LinkedHashedSet -> O(n)
//Set<Integer>st= new LinnkedHashSet<>();
//        st.add(10);
//        st.add(10);st.add(10);
//        st.add(30);
//        st.add(30);
//        st.add(20);
//        st.add(20);
//        System.out.println(st);

        //***** TreeSet -> log(n)
//        Set<Integer>st= new TreeSet<>();
//        st.add(10);
//        st.add(10);st.add(10);
//        st.add(30);
//        st.add(30);
//        st.add(20);
//        st.add(20);
//        System.out.println(st);

    }
}
