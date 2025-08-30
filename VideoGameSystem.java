import javax.swing.JOptionPane;

public class VideoGameSystem {
    public static void main(String[] args) {
        VideoGame[] gameItems = new VideoGame[3];
        
        // Creating video game objects - 2 PC games, 1 Console game
        gameItems[0] = new PCGame("Minecraft", 2011, "Mojang");
        gameItems[1] = new ConsoleGame("The Last of Us", 2013, "PlayStation");
        gameItems[2] = new PCGame("Stardew Valley", 2016, "ConcernedApe");
        
        // Get user input for title search
        String option = JOptionPane.showInputDialog(null, "Enter a title to view details about a specific video game.");
        
        // Check if input is empty
        if (option != null && option.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Empty input provided. Displaying all video games.");
            displayAllGameItems(gameItems);
            return;
        }
        
        // If option is not null, proceed with search
        boolean validTitle = false;
        if (option != null) {
            // Convert input to uppercase for case-insensitive comparison
            String upperOption = option.toUpperCase();
            
            switch (upperOption) {
                case "MINECRAFT":
                    gameItems[0].popupDetails();
                    validTitle = true;
                    break;
                case "THE LAST OF US":
                    gameItems[1].popupDetails();
                    validTitle = true;
                    break;
                case "STARDEW VALLEY":
                    gameItems[2].popupDetails();
                    validTitle = true;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Video game not found: " + option);
                    break;
            }
            
            // Ask if user wants to see all games
            if (validTitle || !validTitle) {
                String response = JOptionPane.showInputDialog(null,
                    "Would you like to see information for all video games as well? (yes/no)",
                    "Yes");
                
                if (response != null && response.equalsIgnoreCase("yes")) {
                    displayAllGameItems(gameItems);
                }
            }
        }
    }
    
    // Extracted method to display all video games
    private static void displayAllGameItems(VideoGame[] gameItems) {
        System.out.println("\nHere is the data for all video game items:");
        for (int i = 0; i < gameItems.length; i++) {
            System.out.println("Video Game Item " + (i + 1) + ":");
            gameItems[i].displayInfo();
        }
    }
}

class VideoGame {
    String title;
    int releaseYear;
    
    public VideoGame(String title, int releaseYear) {
        this.title = title;
        this.releaseYear = releaseYear;
    }
    
    public void displayInfo() {
        System.out.println("Title: " + title.toUpperCase() +
                          "\nRelease Year: " + releaseYear);
    }
    
    public void popupDetails() {
        JOptionPane.showMessageDialog(null, "You selected " + title.toUpperCase() +
                                     "\nReleased in: " + releaseYear);
    }
}

class PCGame extends VideoGame {
    String developer;
    
    public PCGame(String title, int releaseYear, String developer) {
        super(title, releaseYear);
        this.developer = developer;
    }
    
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: PC Game" +
                          "\nDeveloper: " + developer);
    }
}

class ConsoleGame extends VideoGame {
    String consoleExclusivity;
    
    public ConsoleGame(String title, int releaseYear, String consoleExclusivity) {
        super(title, releaseYear);
        this.consoleExclusivity = consoleExclusivity;
    }
    
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Console Game" +
                          "\nConsole Exclusivity: " + consoleExclusivity);
    }
}
