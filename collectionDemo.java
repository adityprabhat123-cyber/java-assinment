import java.util.*;

public class CollectionDemo. {
    public static void main(String[] args) {

        // 1. ArrayList
        System.out.println("---- ArrayList Example ----");
        ArrayList<String> students = new ArrayList<>();

        students.add("Arun");
        students.add("Priya");
        students.add("Rahul");
        students.add("Priya"); // duplicate allowed

        System.out.println("Student List: " + students);

        System.out.println("Student at index 2: " + students.get(2));


        // 2. LinkedList
        System.out.println("\n---- LinkedList Example ----");
        LinkedList<String> songs = new LinkedList<>();

        songs.add("Song A");
        songs.add("Song B");
        songs.add("Song C");
        songs.add("Song D");

        System.out.println("Playlist: " + songs);


        // 3. HashSet
        System.out.println("\n---- HashSet Example ----");
        HashSet<String> usernames = new HashSet<>();

        usernames.add("user1");
        usernames.add("user2");
        usernames.add("user3");
        usernames.add("user2"); // duplicate

        System.out.println("Usernames: " + usernames);


        // 4. HashMap
        System.out.println("\n---- HashMap Example ----");
        HashMap<Integer, String> employees = new HashMap<>();

        employees.put(101, "John");
        employees.put(102, "Sara");
        employees.put(103, "Mike");
        employees.put(104, "Emma");

        System.out.println("Employee Map: " + employees);

        System.out.println("Employee with ID 102: " + employees.get(102));
    }
}