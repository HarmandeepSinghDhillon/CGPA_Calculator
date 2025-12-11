import java.util.*;
public class calculate{
    public void printer(int cnt){
        System.out.print("Enter the " + cnt);
        if (cnt == 1){
            System.out.print("st");
        } else if (cnt == 2){
            System.out.print("nd");
        } else if (cnt == 3){
            System.out.print("rd");
        } else{
            System.out.print("th");
        }
        System.out.println(" subject {sub_name, marks, credit}");
    }
    public String gradeUpdater(int m){
        if (m >= 87) return "O";
        else if (m >= 75 && m < 87) return "A+";
        else if (m >= 65 && m < 75) return "A";
        else if (m >= 55 && m < 65) return "B+";
        else if (m >= 50 && m < 55) return "B";
        else if (m >= 45 && m < 50) return "C";
        else if (m > 40 && m < 45) return "D";
        else if (m > 30 && m <= 40) return "E";
        else if (m <= 30) return "F";
        else return "error";
    }
    public double cgpa(Map<String,String> g, Map<String,Integer> c){
        int sum = 0;
        int cr_sum = 0;
        for (Map.Entry<String,String> i : g.entrySet()){
            String sub = i.getKey();
            String gr = i.getValue();
            int a = 0;
            if (gr.equalsIgnoreCase("O")) a = 10;
            else if (gr.equalsIgnoreCase("A+")) a = 9;
            else if (gr.equalsIgnoreCase("A")) a = 8;
            else if (gr.equalsIgnoreCase("B+")) a = 7;
            else if (gr.equalsIgnoreCase("B")) a = 6;
            else if (gr.equalsIgnoreCase("C")) a = 4;
            else if (gr.equalsIgnoreCase("D")) a = 3;
            else if (gr.equalsIgnoreCase("E")) a = 2;
            else if (gr.equalsIgnoreCase("F")) a = 1;
            int cr = c.get(sub);
            sum += (a*cr);
            cr_sum += cr;
        }
        double tcgpa = (double)sum /cr_sum;
        return tcgpa;
    }
}