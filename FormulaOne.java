import javax.swing.JOptionPane;

public class FormulaOne {
    public static void main(String[] args){
        String favorite = JOptionPane.showInputDialog("What is your favorite thing?");
        
        
        for(int i = 0; i < 10; i++){
            JOptionPane.showMessageDialog(null, favorite);
            
        }
        JOptionPane.showMessageDialog(null, "The Favorite For Loop Is Complete");
        
    }
}