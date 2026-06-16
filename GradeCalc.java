import java.util.ArrayList;

public class GradeCalc {
    public ArrayList<String> lettergrade;

    public GradeCalc(ArrayList<String> lettergrades) {
        this.lettergrade = lettergrades;
    }

    public ArrayList<Double> LettertoNumber() {
        ArrayList<Double> numberGrades = new ArrayList<>();

        for (int i = 0; i < lettergrade.size(); i++) {
            switch (lettergrade.get(i)) {
                case "A": numberGrades.add(4.0); break;
                case "B": numberGrades.add(3.0); break;
                case "C": numberGrades.add(2.0); break;
                case "D": numberGrades.add(1.0); break;
                case "F": numberGrades.add(0.0); break;
            }
        } return numberGrades;
        
    }

    public Double GPA() {
        Double numberGradesTotal = 0.0;

        for (int i = 0; i < LettertoNumber().size(); i++) {
            numberGradesTotal += LettertoNumber().get(i);
        }
        return numberGradesTotal/LettertoNumber().size();
    }
}