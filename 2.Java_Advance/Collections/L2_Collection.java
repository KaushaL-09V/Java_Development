
/*-->iterable
      |-->Collection (Group able in nature,To store different element(Object) in group)
      |    |-->List(Allowed Duplicate Object,Growable in nature,No fixed Value)
      |    |     :Implemented classes is :{ArrayList,LinkedList,Vector->Stack}
      |    |       |-->ArrayList :   {Growable,Index base,Order preserve,Duplicability}
      |    |       |                (->IndexBased,
      |    |       |                 ->Allowed Duplicate Object,
      |    |       |                 ->IndexBased (inOrder form),
      |    |       |                 ->Growable in nature(Dynamic Size)(Initial Size:10),
      |    |       |                 ->Generic ->HomoGenus(Previous version of java can store any data in single list),
      |    |       |                 ->Previous version of java was heterogeneous)
      |    |       |                 ->Null Insertion can Happen
      |    |       |             :    It implements List<E>, RandomAccess, Cloneable, java.io.Serializable.
      |    |       |             :---RandomAccess---:  Marker Interface-> (interface that have No Method)
      |    |       |                                                   (Jvm Responsibility That return in order of 1)
      |    |       |                                                   (if we implement RandomAccess Than Jvm make it order able )
      |    |       |                                                   (Any Element can be access in  O(1) Time interval)
      |    |       |             :---Cloneable--- -> If any Class Implement/inherit This class then That class made clone object
      |    |       |                              -> Java.lang (Package)
      |    |       |             :--java.io.Serializable->When Object form data put into JDBC(Tabular form)
      |    |       |                                   ->To use(data) to convert One form to another form *BUT*
      |    |       |                                   ->Object data-> Http Protocol-> pipeline->Byte stream->Store in tabular form
      |    |       |                                   ->Also Marker Interface
      |    |       |-->LinkedList: {Best Choice when Frequent operation in insertion and deletion}
      |    |       |             : Preserve insertion order,No indexBased System,Allowed Duplicate,Null insertion
      |    |       |-->Vector    :{AL(NonSynchronized,MultiThreading,High Performance,Size low,Data Inconsistency high),
      |    |       |                Vector(Synchronized,No MultiThreading,Low Performance,size high,Data Inconsistency low)}
      |    |-->Set {Not allowed Duplicates,Not Preserve Insertion order(Randomly insert),No Index Based,No hydrogenous}
      |    |      : Implemented classes is {Hashset->(LinkedHashSet),Sortedset->(NavigableSet->TreeSet)}
      |    |          -->Hashset{No Duplicate,no insertion order,No index Based ,75% fill Ratio}
      |    |              :It implements Set<E>, Cloneable, java.io.Serializable
      |    |          -->Sortedset
      |    |-->Queue {FIFO}
      |          :   Implemented classes is {PriorityQueue,BlockingQueue->(PriorityBQ,LinkedBQ)}
      |-->Map (Another type of Collection)
          |-->HashMap->(LinkHM)
          |-->WeakHashMap
          |-->IdentityHashMap
          |-->SortedMap->(NavigableMap->TreeMap)
          |-->HashTable{Dictionary->HashTable->Properties}

*/



import java.util.HashSet;
import java.util.Set;

public class L2_Collection {
    public static void main(String[] args) {

/* Set: {No Duplicate,Randomly Insertion(insertion order not preserved)} */
        Set<Integer> set=new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10);        //Not allowed Duplicate (Use internally map)
        System.out.println(set);

    }
}