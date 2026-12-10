package com.xworkz.collections;

import java.util.HashMap;
import java.util.Map;

public class MapMethodsRunner {
    public static void main(String[] args) {
/*

        Map<Integer, String> map = new HashMap<>();
        map.put(1, "pen");
        map.put(2, "pencil");
        map.put(3, "bike");
        System.out.println("map : " + map);

        Map<Integer, String> map1 = new HashMap<>();
        map1.put(3, "car");
        map1.put(5, "Tyre");
        map1.put(1, "facebook");
        System.out.println("map1 : " + map1);

        //if data id added same key the old data is vanished and new keys are updated.
        //if data id added different  keys then all keys are added.
        map.putAll(map1);//map1 collection is added to map
        map1.putAll(map);
        System.out.println("after put all method.........");
        //System.out.println("map1 collection is added to map deleting old data replacing new data ");
        System.out.println("map : " + map);
        System.out.println("map1 : " + map1);


        Set<Integer> keySet = map.keySet();
        System.out.println(keySet);

        Set<Integer> keySet1 = map1.keySet();//it returns only keys.
        System.out.println(keySet1);

        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        System.out.println("entries of map : " + entries);

        Set<Map.Entry<Integer, String>> entries1 = map1.entrySet();//it returns set of all elements
        System.out.println("entries of map 1 :" + entries1);

        map.clear(); //delete all element in collection.
        System.out.println("Map clear: "+map);
        map1.clear();
        System.out.println("map clear : "+map1);

        boolean isEmpty = map.isEmpty();//it Check weather the collection is empty or not and it returns boolean.
        System.out.println(isEmpty);

        boolean isEmpty1 = map1.isEmpty();
        System.out.println(isEmpty1);

        String s = map.replace(1, "bmw");
        System.out.println("map repace key value using key 1 : " + map);
        map1.replace(2, "");
        System.out.println("map1 replace value as empty using key 2 " + map1);

        map.replace(1, "bmw", "jaguar");//It replace values using key and it return type is 2 parameter it returns int or String or object,and 3 parameter it returns boolean
        System.out.println(map);

        map1.replace(2, "", "gym");
        System.out.println(map1);

        int size = map.size();
        System.out.println("size of map : " + size);

        int size1 = map1.size();//size of collection
        System.out.println("size of map1 : " + size1);


        Collection<String> mapValues = map.values();
        System.out.println("mapValues : " + mapValues);

        Collection<String> map1Values = map1.values();//it returns only values and it returns type is Collection
        System.out.println("map1Values ; " + map1Values);

        boolean containsKey = map1.containsKey(3);//key is containing or not  and it returns boolean.
        System.out.println("containsKey : " + containsKey);


        String remove=map.remove(1);//remove value using key.
        System.out.println(remove);
        System.out.println(map);

       java.lang.String remove1 = map1.remove(2);
        System.out.println(remove1);
        System.out.println(map1);

        System.out.println("map : "+map);
        boolean remove2=map.remove(5,"Tyre");
        System.out.println(remove2);
        System.out.println(map);
*/

        Map<String, Integer> map = new HashMap();
//map.put()

        int h="shiva".hashCode();
        System.out.println("hash code : "+h);

        //hashcode to hash value
        int hash=h^(h>>>16);
        System.out.println(hash);//109406426

       int hashValue= hash & 15;
        System.out.println(hashValue); //index



    }
}
