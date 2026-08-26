package java8Features.optional;

import java.util.Optional;

class Student{
    private String name;
    private int rollNum;

    public Student(String name,int rollNum) {
        this.name = name;
        this.rollNum = rollNum;
    }
    public String getName() {
        return name;
    }
    public int getRollNum() {
        return rollNum;
    }

    @Override
    public String toString() {
       return name;
    }
}


public class Optional_Class {

    public static void main(String[] args) {

        Optional<String> name = Optional.of("Jonas");             // .of
        System.out.println(name);

        String text = "Martha";
        Optional<String> optional = Optional.of(text);
        System.out.println(optional);

        Optional<Integer> num = Optional.empty();                      // .empty
        System.out.println(num);

        Optional<Integer> dark = Optional.empty();

        String text2 = "khan";
        Optional<String> optional1 = Optional.ofNullable(text2);       // .ofNullable
        System.out.println(optional1);


        System.out.println("============ Methods of Optional =============");

        System.out.println(name.get());                                 // get

        System.out.println(name.isPresent());                           // isPresent

        System.out.println(num.isEmpty());                              // isEmpty

        name.ifPresent(n -> System.out.println(n));               // ifPresent
        name.ifPresent(System.out::println);

        System.out.println(name.orElse("unknown"));               //orElse
        System.out.println(num.orElse(0));

        System.out.println(name.orElseGet(()-> "unknown"));            // orElseGet

        //System.out.println(num.orElseThrow());                         // orElseThrow

        //System.out.println(num.orElseThrow(()->new RuntimeException("Not found")));


        Optional<Integer> length = name.map(String::length);           // map
        System.out.println(length);

        Student student = new Student("khan",9);
        Optional<String> s = Optional.of(student)
                .map(Student::getName)
                .map(String::toUpperCase);
        System.out.println(s);

        Optional.ofNullable(student)
                .map(Student::getName)
                .map(String::toUpperCase)
                .ifPresent(System.out::println);


                                                                     // flatMap pending


        Optional<Integer> age = Optional.of(20);
        Optional<Integer> result =
                age.filter(a -> a >= 18);                     // filter
        System.out.println(result);

        Optional<Integer> rollNum = Optional.of(student.getRollNum());

        Optional<Integer> rollResult =
                rollNum.filter(a -> a == 10);
        System.out.println(rollResult);


        Optional<String> user = Optional.empty();
        Optional<String> guest = user.or(()-> Optional.of("Guest"));        // or
        System.out.println(guest);

        Optional<String> guest2 = name.or(()-> Optional.of("Guest 2"));
        System.out.println(guest2);


        Optional<String> names = Optional.of("Martha");
        names.stream()                                                     // stream
                .map(String::toUpperCase)
                .forEach(System.out::println);



    }
}
