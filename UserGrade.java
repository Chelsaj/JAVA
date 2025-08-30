import javax.swing.JOptionPane;

public class UserGrade {
    public static void main(String[] args) {
       int [] scores = {90, 80, 70, 60, 50};
       char [] grades = {'A', 'B', 'C', 'D', 'F'};

       String input = JOptionPane.showInputDialog("Enter your score:");
       int score = Integer.parseInt(input);
       char letterGrade;

       switch (score / 10) {
           case 10:
           case 9:
               letterGrade = 'A';
               break;
           case 8:
               letterGrade = 'B';
               break;
           case 7:
               letterGrade = 'C';
               break;
           case 6:
               letterGrade = 'D';
               break;
           default:
               letterGrade = 'F';
       }
         JOptionPane.showMessageDialog(null, "Your grade is: " + letterGrade);
    }
}

