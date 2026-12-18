package com.xworkz.collections.concurrentmodificationexception;

import java.lang.invoke.MethodHandleInfo;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;

public class ConCurrentModificationExceptionProblemAndSolution {

    public static void main(String[] args) {
        // when iterating an element in collection we intermediately  perform modification operation (add or remove) jvm will throw ConCurrentModificationException.
        //list
        List<String> list=new CopyOnWriteArrayList<>();//this class don't throw the exception it will copy entire list that modification operation
        list.add("watch");
        list.add("cloth");

        Iterator iterator=list.iterator();
        list.add("mobile");                             //it not throw exception because we use CopyOnWriteArrayList class
        while (iterator.hasNext()) {

            System.out.println( "iterator : "+iterator.next());

        }
        Set<Character > set1=new LinkedHashSet<>();
        set1.add('k');
        set1.add('a');

        Iterator iterator1=set1.iterator();
        while (iterator1.hasNext()){
         //   set1.remove('a');                                    //ConCurrentModificationException
            System.out.println("set1 element : "+iterator1.next());
        }
//solved by using below class for set
        Set<String> set=new ConcurrentSkipListSet<>(); // or CopyOnWriteArraySet or
        set.add("shirt");
        set.add("pant");

        for (String s:set){
            set.add("banner");
            System.out.println("set : "+s);
        }


        Map<Integer,String> map=new HashMap<>();
        map.put(1,"biryani");
        map.put(2,"Pizza");

        Iterator iterator2=map.values().iterator();
        while (iterator2.hasNext()){
          //  map.remove(1,"biryani");      //ConCurrentModificationException
            System.out.println("map values : "+iterator2.next());
        }
        //to solve this exception using  ConcurrentSkipListMap

        Map<String,Integer> map1=new ConcurrentSkipListMap<>();
        map1.put("chair",1);
        map1.put("charger",2);

        Iterator iterator3=map1.entrySet().iterator();
        while (iterator3.hasNext()){
            map1.remove("chair",1);
            System.out.println("map1 elements : "+iterator3.next());
        }
        Queue<String> queue=new PriorityQueue<>();
        queue.add("baloon");
        queue.add("Orange");
        queue.add("Apple");

        System.out.println("queue elements  : "+queue);
    }
}
