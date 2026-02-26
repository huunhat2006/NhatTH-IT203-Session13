import java.util.Arrays;
import java.util.Collections;
import java.util.ArrayList;

public class B2 {
    public static void main(String[] args) {
        ArrayList<String> input = new ArrayList<>(Arrays.asList("Paracetamol", "Ibuprofen", "Panadol", "Paracetamol", "Aspirin", "Ibuprofen"));

        System.out.println("Input: " + input);

        ArrayList<String> result = new ArrayList<>();

        for (String medicine : input) {
            if (!result.contains(medicine)) {
                result.add(medicine);
            }
        }

        Collections.sort(result);

        System.out.println("Output: " + result);
    }
}

