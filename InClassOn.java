

import javax.swing.JOptionPane;
class CompareStrings {
     public static void main(String[] args) {
        String input1 = JOptionPane.showInputDialog("Enter first string:");
        String input2 = JOptionPane.showInputDialog("Enter second string:");

        if (input1.equals(input2)) {
            System.out.println("TRUE");
        } else {
            System.out.println("FALSE");
            }
        if (input2.contains(" ")) {
            System.out.println("Second string has whitespace.");
        } else {
            System.out.println("Second string has no whitespace.");
        }
        }
    }

    



    