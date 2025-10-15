package lesson23;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Lesson23 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
//        list.add(900);
//        list.add(900);
//        list.add(2, 100);
//        System.out.println(list.set(2, 900));
//        System.out.println(list);
//        Integer i = 900;
//        int i = 900;
//        list.remove(Integer.valueOf(i));
//        list.removeFirst();
//        list.removeLast();
        System.out.println(list.size());



        List<Object> list2 = new ArrayList<>(1000);
        List<Integer> integers = new ArrayList<>(list);
        System.out.println(integers);

//
//        System.out.println(list.get(0));
    }

    private static void print(List<Integer> list){

    }
}
