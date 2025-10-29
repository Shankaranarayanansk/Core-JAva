package  Collections.Map;

import java.util.EnumMap;

enum Day
{
    Monday,Tuesday,Wed,Thurs,Fri,Sat,Sun;
}
public class Enum {
    public static void main(String[] args) {
        EnumMap<Day,String>arr = new EnumMap<>(Day.class);
        arr.put(Day.Fri,"Back day");
        arr.put(Day.Monday,"Chest day");
        System.out.println(arr);
    }
}
