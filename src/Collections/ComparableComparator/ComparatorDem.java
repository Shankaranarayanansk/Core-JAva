package Collections.ComparableComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ComparatorDem implements Comparator<ComparatorDem> {

    Integer id;
    String name;
    Integer age;
    String role;

    // Constructor with id also
    public ComparatorDem(Integer id, String name, Integer age, String role) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.role = role;
    }

    // Empty constructor (needed for comparator object)
    public ComparatorDem() {
    }

    @Override
    public String toString() {
        return "Emp.id=" + id + " Name=" + name + " Age=" + age + " Role=" + role;
    }

    // Comparator implementation (by id)
    @Override
    public int compare(ComparatorDem obj1, ComparatorDem obj2) {
        //  return obj1.id.compareTo(obj2.id);
        // return  obj2.id.compareTo(obj1.id);
        if (obj1.id > obj2.id) {
            return 1; 
        }else if (obj1.id < obj2.id) {
            return -1; 
        }else {
            return 0;
        }

    }

    public static void main(String[] args) {
        ArrayList<ComparatorDem> arr = new ArrayList<>();
        arr.add(new ComparatorDem(103, "Shankar", 21, "Developer"));
        arr.add(new ComparatorDem(101, "Sneka", 20, "Tester"));
        arr.add(new ComparatorDem(102, "Sathish", 22, "Analyst"));

        System.out.println("Before Sorting:");
        System.out.println(arr);

        // Sort by id using comparator
        Collections.sort(arr, new ComparatorDem());
        for (ComparatorDem al : arr) {
            System.out.println(al);
        }
    }
}
