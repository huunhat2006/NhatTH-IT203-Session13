import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
public class B3 {

    public static <T> List<T> findCommonPatients(List<T> listA, List<T> listB){

        List<T> result = new ArrayList<>();
        for(T item : listA){
            if(listB.contains(item) && !result.contains(item)){
                result.add(item);
            }
        }
        return result;
    }

    public static void main(String[] args) {

        List<Integer> test1 = Arrays.asList(101,102,105);
        List<Integer> test2 = Arrays.asList(102,105,108);

        System.out.println("Output: " + findCommonPatients(test1,test2));

        List<String> test3 = Arrays.asList("DN01","DN02","DN03");

        List<String> test4 = Arrays.asList("DN02","DN04");

        System.out.println("Output: " + findCommonPatients(test3,test4));
    }
}