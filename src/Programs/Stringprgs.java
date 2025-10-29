package Programs;
public class Stringprgs {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Welcome");
        sb.append("to my home");
        // sb = "Wel";//can't be literals
        sb = new StringBuffer("Getting ");
        sb.reverse();
        System.out.println(sb);     

    }

}
