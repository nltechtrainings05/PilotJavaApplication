package optionalintro;

import java.util.List;
import java.util.stream.Collectors;

public class MethodRefMain {
    static void main() {
        List<String> namesList = List.of("NLTech", "Java", "StreamAPI");
        List<String> upperCaseNames = namesList.stream()
                .map(String::toUpperCase)
                .toList();

    }
}
