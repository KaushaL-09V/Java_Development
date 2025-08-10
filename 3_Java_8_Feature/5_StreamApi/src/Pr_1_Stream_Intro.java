/*
Stream is Interface, process the object of collection .
present in java.util.stream.Stream

1.we get stream by invoke stream() on top of collection object
2.There are two ways to process the objects
    -->1.Configuration
        --> a. filter() : Use to filter objects on the basis of boolean condition
        --> b. map() : Use if you make a new object for every present in Collection
    -->2.Processing
        --> a.  count()
        --> b.  min()
        --> c.  max()
        --> d.  toArray()
 */


/*
            Theere are many Stream terminal operation
 */


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Pr_1_Stream_Intro {
    public static void main(String[] args) {

        ArrayList<Integer> l1 = new ArrayList<Integer>(Arrays.asList(10,20,30,40,50));
        System.out.println(l1);


/*
            You want to filter out the object in the collection
            Rule greater than 20

 */
        List<Integer> collect = l1.stream().filter(i -> i>20).collect(Collectors.toList());
        System.out.println(collect);

        //Wap to take out the final list where we are adding five to each elements.
        System.out.println("Adding five in each elements");
        List<Integer> collect2 = l1.stream().map(i -> i + 5).collect(Collectors.toList());
        System.out.println(collect2);





    }
}
