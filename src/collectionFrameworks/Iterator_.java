package collectionFrameworks;

/*An Iterator in Java is an interface used to traverse (access) elements of a collection
one by one without needing to know how the collection is implemented internally.*/

/*ListIterator in Java is an interface used to traverse elements of a List in both
directions (forward and backward).*/

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Iterator_ {
    public static void main(String[] args) {



        ArrayList<String> names = new ArrayList<>();

        names.add("Ayan");
        names.add("owais");
        names.add("priya");
        names.add("harry");
        names.add("akmal");

        Iterator<String> iterator = names.iterator();
        System.out.println(iterator.next());

        while (iterator.hasNext()){             // It has 3 methods - hasNext, Next, remove
            String name = iterator.next();
            if (name.equals("harry")){
                iterator.remove();
                break;
            }
        }
        System.out.println(names);


        /* LIST ITERATOR */


        ArrayList<Integer> numbers = new ArrayList<>();  // It has 7 methods hasNext,next,hasPrevious,previous,remove,set,add
        numbers.add(10);
        numbers.add(100);
        numbers.add(50);

        ListIterator<Integer> listIterator = numbers.listIterator();
        while (listIterator.hasNext()){
            int number = listIterator.next();
            if (number == 100){
                listIterator.remove();
                break;
            }
        }
        System.out.println(numbers);





/* ITERATOR WITH CLASSES */

//        ArrayList<Student> students = new ArrayList<>();
//
//        students.add(new Student("Ayan",101,98));
//        students.add(new Student("owais",102,88));
//
//        Iterator<Student> iterator = students.iterator();
//        System.out.println(iterator.next());
//
//        while (iterator.hasNext()){
//            Student student = iterator.next();
//            if (student.getId() == 102){
//                iterator.remove();
//                break;
//            }
//        }
//        System.out.println(students);
//
//
//
//        ListIterator<Student> listIterator = students.listIterator();
//
//        while (listIterator.hasNext()){
//            Student student = listIterator.next();
//            if (student.getId() == 101){
//                listIterator.set(new Student("Khan",55,45));
//            }
//        }
//
//        System.out.println(students);
    }
}
