import javax.swing.JOptionPane;

public class InClassAssignment {
    public static void main(String[] args) {
       int score = Integer.parseInt(JOptionPane.showInputDialog("Enter your score:"));
       if (score >= 90) {
           System.out.println("A");
       } else 
            if (score >= 80) {
           System.out.println("B");
       } else if (score >= 70) {
           System.out.println("C");
       } else 
            if (score >= 60) {
           System.out.println("D");
       }    else {
                System.out.println("withdraw");
       }
    }
}

