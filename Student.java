import java.util.ArrayList;

public class Student {
    public String Name;
    public ArrayList<String> classes;
    public ArrayList<String> lettergrade;

    public Student (String Name, ArrayList<String> classes, ArrayList<String> lettergrades) {
        this.Name = Name;
        this.classes = classes;
        this.lettergrade = lettergrades;
    }

}