import java.util.ArrayList;

public class StreamExample {
    public static void main(String[] args) {

        ArrayList<Integer> salaries = new ArrayList<>();

        salaries.add(30000);
        salaries.add(55000);
        salaries.add(45000);
        salaries.add(70000);
        salaries.add(60000);

        salaries.stream()
                .filter(s -> s > 50000)
                .forEach(s -> System.out.println(s));
    }
}
