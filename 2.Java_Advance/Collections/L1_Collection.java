/* To Way of Communication :Data Will be transfer
Way of communication Will be:
---------------------How to store data in application-----------------
         ->(Primitive datatypes):---->Variable (int,float,boolean,char,String)
         ->Array
         ->Class of Object:
             ------->Class employee{
                        int id;
                        String name;
                        Double Salary;
                      }
         ->Array of Object
         ->Collections of Objects-->TO Represent single entity to represent then Go for collection
                                 -->To Represent Different Object and Combine & Use it

----------------------------Collection-------------------------------
          ->It means A group Of Objects
          ->Have different Hierarchy
          ->Search On Google Collection FrameWork Hierarchy
          -->Collection is interface
          -->inherit different Classes(List,Queue,set,map)

          -->iterable
            -->Collection
                -->List
                     -->ArrayList:   (->IndexBased,
                                      ->Allowed Duplicate Object,
                                      ->IndexBased (inOrder form),
                                      ->Growable in nature(Dynamic Size)(Initial Size:10),
                                      ->Generic ->HomoGenus(Previous version of java can store any data in single list),
                                      ->Previous version of java was heterogeneous)
                                 :    It implements List<E>, RandomAccess, Cloneable, java.io.Serializable.
                                 :    RandomAccess:  Marker Interface-> (interface that have No Method)
                                                                        (Jvm Responsibility That return in order of 1)
                                                                        (if we implement RandomAccess Than
                                                                        Jvm make it order able )
                                                  :  Cloneable       -> If any Class Implement/inherit This class then
                                                                        That class made clone object
                                                  :java.io.Serializable->When Object form data put into JDBC(Tabular form)
                                                                       ->To use(data) to convert One form to another form *BUT*
                                                                       ->Object data-> Http Protocol-> pipeline->Byte stream->Store in tabular form
                                                                       ->Also Marker Interface
                     -->LinkedList

 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class L1_Collection {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();

/*      List        -->Interface
        <Integer>   -->Wrapper Classes
        list        -->Object
        new         -->Allocate Memory
        Arraylist<> -->List is interface so we can't make
                       it object so Arraylist(Class) Implements it
                       so we make it object */


//    ----------->To Check List is empty or not <-------

        if(list.isEmpty()){
            System.out.println("List is empty");
        }else {
            System.out.println("List is not empty");
        }
//    -----------> TO Add Elements on List <---------
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(10);       //Allowed Duplicate value

//     ----------> To Print the list <------------
        System.out.println("Print entire list"+list);

//      --------->To Find the index value <-----------
        System.out.println("Index at 2nd index:"+list.get(2));

//        ------->To Traverse In list <------------
        System.out.println("To Traverse");
        for(int data:list){
            System.out.println(data);
        }
        System.out.println("Another arraylist ");
//       ---------> To Remove elements <------------(remove(index))

        ArrayList<Integer> list2=new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            list2.add(i);
        }
        System.out.println("List is "+list2);
        System.out.println("Enter the index to Remove :");

        Scanner sc=new Scanner(System.in);
        int index=sc.nextInt();
        if(index <=list2.size()-1){
            list2.remove(index);
            System.out.println("List is :"+list2);
        }
        else {
            System.out.println("No Such Index Found");
        }


//  ----------->To Check the elements <-------------
        System.out.println("Enter the elements to found");
        int elements=sc.nextInt();
        if (list2.contains(elements)){
            System.out.println("Yes list contain typed elements");
            System.out.println("List is :" + list2);
        }else {
            System.out.println("No Such Elements Found");
        }

//-----------> To CHeck Index of elements <-----------
        System.out.println("Index of typed element id: "+list2.indexOf(elements));
    }
}
