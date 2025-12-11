import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CGPA_Calculator {
    public static void main(String[] arg){
        calculate c = new calculate();
        Scanner sc = new Scanner(System.in);
        Map<String,Integer> subjects = new HashMap<>();
        Map<String,Integer> credit = new HashMap<>();
        Map<String,String> grades = new HashMap<>();
        int cnt = 0;
        while (true){
            c.printer((cnt+1));
            System.out.print("Subject: ");
            String sub_name = sc.nextLine();
            if (sub_name.equalsIgnoreCase("done")) break;
            System.out.print("Marks: ");
            if (sc.hasNextInt()){
                int marks = sc.nextInt();
                subjects.put(sub_name, marks);
                sc.nextLine();
            } else{
                System.out.println("Please enter a integer.");
                sc.nextLine();
                System.out.print("Marks: ");
                if (sc.hasNextInt()){
                    int marks = sc.nextInt();
                    subjects.put(sub_name, marks);
                    sc.nextLine();
                } else {
                    System.out.println("Ending...");
                    sc.nextLine();
                    break;
                }
            }
            System.out.print("Credit: ");
            if (sc.hasNextInt()){
                int crdt = sc.nextInt();
                credit.put(sub_name, crdt);
                sc.nextLine();
                cnt++;
            } else{
                System.out.println("Please enter a integer.");
                sc.nextLine();
                System.out.print("Credit: ");
                if (sc.hasNextInt()){
                    int crdt = sc.nextInt();
                    credit.put(sub_name, crdt);
                    sc.nextLine();
                    cnt++;
                } else {
                    System.out.println("Ending...");
                    sc.nextLine();
                    break;
                }
            }
        }
        for (Map.Entry<String, Integer> i : subjects.entrySet()){
            String sub = i.getKey();
            int mark = i.getValue();
            String grade = c.gradeUpdater(mark);
            grades.put(sub, grade);
        }
        double cg = c.cgpa(grades, credit);
        System.out.printf("Your CGPA is:- %.2f%n", cg);
        sc.close();
    }
}