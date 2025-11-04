package basicProblems;
import java.util.*;
import java.util.stream.Collectors;


//Find all even numbers from a list
//
//        Find all strings starting with a specific letter
//
//        Find squares of numbers and remove duplicates
//
//        Count number of elements greater than 10
//
//        Convert list of strings to uppercase
//
//        Sort a list of integers in descending order
//
//        Find max and min number in a list
//
//        Sum of all numbers in a list

public class BasicMain {

    public static void main(String args[]){

        List<String> stringList = List.of("Asutosh","Aman", "Anjali", "Almunai", "Zoo", "Banana");
        List<Integer>  numbers = List.of(1, 2, 33, 99, 5);

        BasicMain basicMain = new BasicMain();

        List<String> startsWithA = basicMain.startWithSpecificCharacters(stringList);
        System.out.println(startsWithA);
        System.out.println(basicMain.squareOfNumbersAndRemoveDuplicates(numbers));
        System.out.println(basicMain.sortInDescendingOrder(numbers));
        System.out.println(basicMain.convertToUpperCase(stringList));
        basicMain.minMaxInList(numbers);
    }

    public List<String> startWithSpecificCharacters(List<String> stringList){

      return  stringList.stream().filter( x -> x.startsWith("A")).collect(Collectors.toList());
    }

    public List<Integer> squareOfNumbersAndRemoveDuplicates(List<Integer> numbers){

        return numbers.stream()
                      .map( x -> x*x)
                      .distinct()
                .collect(Collectors.toList());
    }
    public List<Integer> sortInDescendingOrder(List<Integer> numbers){
        return numbers.stream()
                .sorted( Comparator.reverseOrder())
                .toList();
    }

    public List<String> convertToUpperCase(List<String> stringList){
        return stringList
                .stream()
                .map(String::toUpperCase)
                .toList();
    }

    public void minMaxInList(List<Integer> numbers){
       Integer minVal = numbers.stream()
                .min( (a,b) -> a.compareTo(b))
                .get();

       Integer maxVal = numbers.stream()
               .max(Integer::compareTo)
               .get();
        System.out.println("minimum value:"+ minVal);
        System.out.println("maximum value:"+ maxVal);
    }

    /**
     * ✅ Works only for primitive int[] arrays.
     *
     * Arrays.stream(arr) here gives an IntStream (a primitive stream).
     *
     * max() returns an OptionalInt.
     *
     * OptionalInt is a specialized Optional designed for primitive int values — avoids boxing/unboxing overhead.
     */
    public static int maxUsingStreams(int[] arr) {
        // Your code here

        OptionalInt maxValue =Arrays.stream(arr).max();
        return   maxValue.getAsInt();

        // Use stream().max().getAsInt()
    }


}
