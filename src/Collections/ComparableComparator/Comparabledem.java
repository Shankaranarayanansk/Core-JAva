package Collections.ComparableComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class Comparabledem implements Comparable<Comparabledem> {
    Integer id;
    String Name;
    String Role;

    public Comparabledem(Integer id, String name, String role) {
        this.id = id;
        this.Name = name;
        this.Role = role;
    }

    @Override
    public int compareTo(Comparabledem obj) {
        // Descending order by ID
        // if (id < obj.id)
        //     return 1;
        // else if (id > obj.id)
        //     return -1;
        // else
        //     return 0;
        // return id.compareTo(obj.id);//ascending
        // return (obj.id).compareTo(id);//descending
        return Name.compareTo(obj.Name);//ascend
        
    }

    @Override 
    public String toString() {
        return "ID: " + id + ", Name: " + Name + ", Role: " + Role;
    }

    public static void main(String[] args) {
        ArrayList<Comparabledem> arr = new ArrayList<>();
        arr.add(new Comparabledem(23, "Shankar", "Developer"));
        arr.add(new Comparabledem(21, "Sangavi", "Tester"));
        arr.add(new Comparabledem(25, "Arun", "Manager")); 

        Collections.sort(arr);

        Iterator<Comparabledem> arr2 = arr.iterator();
        while (arr2.hasNext()) {
            System.out.println(arr2.next());
        }
    }
}
