/*
Terminal operation:
       --> 1.toArray()
       --> 2.count()

 */

import java.util.Optional;
import java.util.stream.Stream;

public class Pr_2_Terminal_Operation {
    public static void main(String[] args) {
        System.out.println("-------------1.toArray()--------------------");
        Stream<Integer> s = Stream.of(1,2,3,5,6);
        Object[] array = s.toArray();

        for(Object a:array){
            System.out.print(a+" ");
        }


        System.out.println();
        System.out.println();



        System.out.println("-------------2. count()--------------------");

        Stream<Integer> s2 = Stream.of(1,2,3,5,6);
        long count = s2.count();
        System.out.println(count);


        System.out.println();
        System.out.println();
        System.out.println("-------------3. forEach()--------------------");

        Stream<Integer> s3 = Stream.of(1,2,3,5,6);
        s3.forEach(ele -> System.err.print(ele + " "));



        System.out.println();
        System.out.println();
        System.out.println("-------------4. min() & max()--------------------");
        Stream<Integer> s4 = Stream.of(1,2,3,5,6);
        Stream<Integer> s5 = Stream.of(1,2,3,5,6);

        Optional<Integer> min = s4.min((o1, o2) -> o1.compareTo(02));
        Optional<Integer> max = s5.max((o1, o2) -> o1.compareTo(02));
        System.out.println(min.get()+"Min");
        System.out.println(max.get()+"Max");


        System.out.println();
        System.out.println();
        System.out.println("-------------4.anymatch()--------------------");


    }
}
