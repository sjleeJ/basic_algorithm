package stream;

import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public class basic {
    public List<Integer> test1(List<Integer> numbers){
        return numbers.stream().filter(it-> it%2==0)
                .map(it-> it* it)
                .toList();
    }

    public List<String> test2(List<String> words){
        return words.stream().filter(it-> it.length()>4).map(String:: toUpperCase).toList();
    }

    public int test3(){
        return IntStream.rangeClosed(1,100).filter(it-> it%3==0).sum();
    }

    public List<String> test4(List<Person> persons){
        return persons.stream().filter(it-> it.age >= 20)
                .map(Person::getName).toList();
    }
    public List<Person> test5(List<Person> persons){
        return persons.stream().sorted(Comparator.comparing(Person::getName)).toList();
    }
}
