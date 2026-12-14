package Day25;

import Day25.Student1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    static void main(String[] args) {

        List<Student1> student = new ArrayList<>();

        student.add (new Student1(19,"Nilesh",69));
        student.add (new Student1(20,"Love",55));
        student.add (new Student1(21,"pankaj",49));
        student.add (new Student1(18,"Raj",39));
        student.add (new Student1(18,"Ab",39));

        System.out.println(student);
//        Collections.sort(student, new Comparator<Student1>() {
//            @Override
//            public int compare(Student1 o1, Student1 o2) {
//                return o1.weight - o2.weight;
//            }
//        });


        //**** call fuction from another class*******

        Collections.sort(student, new WeightComparator());
        System.out.println(student);











//        List<Integer> list = new ArrayList<>();
//        list.add(10);
//        list.add(50);
//        list.add(60);
//        list.add(30);
//        list.add(100);
//        list.add(20);
//        System.out.println(list);
//
//        Collections.sort(list);
//        System.out.println(list);

    }
}
