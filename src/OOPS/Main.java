package OOPS;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> ar = new ArrayList<>();
        ar.add(3);
        System.out.println(ar);

        Map<Integer,Integer> mp = new HashMap<>();
        mp.put(1,1);
        mp.put(111,1);
        mp.put(3,1);
        mp.put(4,1);

        Map<Integer,Integer> mp2 = new HashMap<>();
        mp2.put(1,1);
        mp2.put(111,1);
        mp2.put(3,1);
        mp2.put(4,1);

        System.out.println(mp == mp2);
        System.out.println(mp.equals(mp2));

        Set<Integer> set = new HashSet<>();
        set.add(1);
    }
}

