import javax.swing.JOptionPane;

public class School {
    public static void main(String[] args) {
        int year = Integer.parseInt(JOptionPane.showInputDialog("What year are you in?") );
        switch(year) {
            case 1:
                System.out.println("Freshman");
                break;
            case 2:
                System.out.println("Sophomore");
                break;
            case 3:
                System.out.println("Junior");
                break;
            case 4:
                System.out.println("Senior");
                break;
            default:
                System.out.println("LEAVE WEIRDO");
        }
    }
}
    
    

