import javax.swing.JOptionPane;
public class QuizScore {
    public static void main(String[] args) {

        int number = 0;
        JOptionPane.showInputDialog("Enter a number: ");
        
        if (number % 5 == 0 )
            System.out.println("HiEven");
            else if (number != 30)
            System.out.println("HiFive");

    }
    
}