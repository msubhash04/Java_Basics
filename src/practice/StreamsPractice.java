package practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class StreamsPractice {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        //Sum of all the numbers...
        Integer sumOfAll = numbers.stream().reduce(0, (a, b) -> a + b);
        System.out.println("The sum of all the Elements : "+sumOfAll);
        //Product of all the numbers...
        Integer prodOfAll = numbers.stream().reduce(1, (a, b) -> a * b);
        System.out.println("The product of all the Elements : "+prodOfAll);
        //Sum of even numbers in the list...
        Integer sumOfEven = numbers.stream().filter(n -> n % 2 == 0).reduce(0, (a, b) -> a + b);
        System.out.println("The Sum of even numbers in the list :  "+sumOfEven);
        //Maximum number in the list...
        Optional<Integer> maxNumber = numbers.stream().sorted(Comparator.reverseOrder()).findFirst();
        System.out.println("The maximum number in the list : "+maxNumber.get());
        //Sum of square of even numbers in list...
        Integer sumOfSquareOfEven = numbers.stream().filter(n -> n % 2 == 0).map(n -> n * n).reduce(0, (a, b) -> a + b);
        System.out.println("The sum of square of even numbers in the list :  "+sumOfSquareOfEven);
    }
}
