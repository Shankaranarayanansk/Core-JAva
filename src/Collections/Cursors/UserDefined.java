package Collections.Cursors;

import java.util.ArrayList;

// Custom class to represent a user
class User {
    int id;
    String name;
    String job;

    // Constructor
    User(int id, String name, String job) {
        this.id = id;
        this.name = name;
        this.job = job;
    }

    // Overriding toString() so printing object shows details
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', job='" + job + "'}";
        // return  "User{id , name , job}";
    }
}

 class UserDefined {

    // Just overriding toString() to differentiate this class
    public String toString() {
        return "This is a UserDefined object";
    }

    public static void main(String[] args) {

        // ------------------------------
        // Example 1: Heterogeneous ArrayList (not type-safe)
        // ------------------------------
        ArrayList al = new ArrayList();  // raw type (can store anything)
        al.add(100);                      // Integer
        al.add("Hello String");           // String
        al.add(45.67);                    // Double
        al.add('F');                      // Character
        al.add(new UserDefined());        // Custom object

        System.out.println("Heterogeneous ArrayList:");
        for (Object obj : al) {
            System.out.println(obj);  // calls toString() of each object
        }

        // ------------------------------
        // Example 2: ArrayList with User objects (type-safe)
        // ------------------------------
        ArrayList<User> arr = new ArrayList<>();
        arr.add(new User(101, "Shankar", "Developer"));
        arr.add(new User(102, "Priya", "Tester"));
        arr.add(new User(103, "Vikram", "Manager"));

        System.out.println("\nUser-defined ArrayList:");
        for (User u : arr) {
            System.out.println(u);   // will call User's toString()
        }

        // ------------------------------
        // Example 3: Accessing values
        // ------------------------------
        User firstUser = arr.get(0);  // getting first element
        System.out.println("\nFirst user details:");
        System.out.println("ID: " + firstUser.id);
        System.out.println("Name: " + firstUser.name);
        System.out.println("Job: " + firstUser.job);

    }
}
