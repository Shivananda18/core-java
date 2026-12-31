package stream;

import com.sun.jdi.Value;

import java.time.temporal.ValueRange;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class streamRunner {

    public static void main(String[] args) {

        List<String> list=new ArrayList<>();
        list.add("watch");
        list.add("cloth");
        list.add("Shoes");
        list.add("Laptop");
        list.add("Bag");

        list.add("cloth");
        list.add("Shoes");
        list.add("Laptop");
        list.add("Bag");


        Iterator iterator=list.iterator();
        while (iterator.hasNext()){

            System.out.println("list elements : "+iterator.next());
        }
        List<String> sort=list.stream().
                sorted(Comparator.reverseOrder()).
                collect(Collectors.toList());
        System.out.println(sort);


        List<String> eq =list.stream().
                filter(equal->equal.isEmpty()).
                collect(Collectors.toList());
        System.out.println(eq);


      List<String> distinct=  list.stream().distinct().collect(Collectors.toList());
        System.out.println("distinct : "+distinct); //distinct not take duplicate objects.


List<Integer> list1=Arrays.asList(9,1,2,8,3,4,5,6);
/*list1.stream().sorted();
        forEach(System.out::println);*/

//list1.forEach(System.out::println);

        Consumer<Integer> consumer=new Consumer<Integer>() {
            @Override
            public void accept(Integer s) {
                System.out.println(s);
            }
        };
      //  list1.forEach(consumer);

        list1.stream().forEach(System.out::println);
    }

}
