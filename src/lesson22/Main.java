package lesson22;

import lesson14.User;

import java.util.ArrayList;
import java.util.Collection;

public class Main {
    public static void main(String[] args) {
//        Map<String, Integer> map = new Map<>("Петя", 789);

        System.out.println(ArrayUtils.isEqual(new Integer[]{1,2,3}, new Integer[]{1,2,3}));
//        Map<String, Integer> new Map<>()
//        System.out.println(Map.key);
//Matrix<User>


        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(10);
        list.add(10);
        Object ob = new User("sjsd", "kfjskdf");
        ArrayList<?> list2 = new ArrayList<Integer>();

    }

    private void print(ArrayList<?> list){

    }
}
