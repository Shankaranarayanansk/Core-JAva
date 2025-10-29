package FileHandling;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Basics {
    public static void main(String[] args) throws IOException {
        File as = new File("C:\\Users\\ASUS\\Downloads\\FileHandling");//after  give your wish name 
        as.mkdir();
        File b = new File("C:\\Users\\ASUS\\Downloads\\FileHandling\\Part1\\Part2");
        b.mkdirs();
        File c = new File("C:\\Users\\ASUS\\Downloads\\FileHandling\\Part1\\Part2\\Index.html");
        c.createNewFile();
        File d = new File("C:\\Users\\ASUS\\Downloads\\FileHandling\\Part1\\Part2\\Index.doc");
        d.createNewFile();
        File e = new File("C:\\Users\\ASUS\\Downloads\\FileHandling\\Part1\\Part2\\Index.txt");
        e.createNewFile();
        File f = new File("C:\\Users\\ASUS\\Downloads\\FileHandling\\Part1\\Part2\\Index.pdf");
        f.createNewFile();

        //Write

        FileWriter f1 = new FileWriter ("C:\\Users\\ASUS\\Downloads\\FileHandling\\Part1\\Part2\\Index.txt");
        f1.write("Welcome to java code source");
        f1.close();

        //reading
        FileReader f2 = new FileReader(e);
        int a ;
        while ((a=f2.read())!=-1) {
            char res = (char)a;
            System.out.print(res);
            // System.out.println();
        }
        Scanner sc = new Scanner(f2);
        while (sc.hasNext()) {
            System.out.println(sc.next());
        }

        //Cheack details
        System.out.println(e.exists());
        System.out.println(e.canExecute());
        System.out.println(e.canRead());
        System.out.println(e.getAbsolutePath());
        System.out.println(e.getName());
        
    }

}
