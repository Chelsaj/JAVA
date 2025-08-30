
import javax.swing.*;

public class MediaInfo {
    public static void main(String[] args)
    {
        MediaContent[] mediaItems = new MediaContent[3];

        // Creating media content objects - reduced to 3 items (2 movies, 1 TV show)
        mediaItems[0] = new Movie("Inception", 2010, "Leonardo DiCaprio");
        mediaItems[1] = new TVShow("Living Single", 1993, 5);
        mediaItems[2] = new Movie("The Godfather", 1972, "Marlon Brando");

        // Get user input for title search
        String option = JOptionPane.showInputDialog(null, "Enter a title to view details about a specific media item.");
        
        // Check if input is empty
        if (option != null && option.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Empty input provided. Displaying all media items.");
            displayAllMediaItems(mediaItems);
            return;
        }

        // If option is not null, proceed with search
        boolean validTitle = false;
        
        if (option != null) {
            // Convert input to uppercase for case-insensitive comparison
            String upperOption = option.toUpperCase();

            switch (upperOption)
            {
                case "INCEPTION":
                    mediaItems[0].popupDetails();
                    validTitle = true;
                    break;
                case "LIVING SINGLE":
                    mediaItems[1].popupDetails();
                    validTitle = true;
                    break;
                case "THE GODFATHER":
                    mediaItems[2].popupDetails();
                    validTitle = true;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Data for '" + option + "' is not available");
                    break;
            }
        }

        if (!validTitle) {
            String response = JOptionPane.showInputDialog(null,
                "Would you like to see information for all media items? (yes/no)",
                "Yea");
            
            if (response != null && response.equalsIgnoreCase("yes")) {
                displayAllMediaItems(mediaItems);
                return;
            }
        } else {
            // If they found a specific media item, ask if they want to see all
            String response = JOptionPane.showInputDialog(null,
                "Would you like to see information for all media items as well? (yes/no)",
                "Yes");
            
            if (response != null && response.equalsIgnoreCase("yes")) {
                displayAllMediaItems(mediaItems);
            }
        }
    }
    
    // Extracted method to display all media items
    private static void displayAllMediaItems(MediaContent[] mediaItems) {
        System.out.println("\nHere is the data for all media content items:");
           
        for (int i = 0; i < mediaItems.length; i++)
        {
            System.out.println("Media Item " + (i + 1) + ":");
            mediaItems[i].displayInfo();
        }
    }
}

class MediaContent {
    String title;
    int releaseYear;

    public MediaContent(String title, int releaseYear)
    {
        this.title = title;
        this.releaseYear = releaseYear;
    }

    public void displayInfo()
    {
        System.out.println("Title: " + title.toUpperCase() + 
                          "\nRelease Year: " + releaseYear);
    }
   
    public void popupDetails()
    {
        JOptionPane.showMessageDialog(null, "You selected " + title.toUpperCase() + 
                                     "\nReleased in: " + releaseYear);
    }
}

class Movie extends MediaContent {
    String leadActor;

    public Movie(String title, int releaseYear, String leadActor)
    {
        super(title, releaseYear);
        this.leadActor = leadActor;
    }

    
    public void displayInfo()
    {
        super.displayInfo();
        System.out.println("Type: Movie" + 
                          "\nLead Actor: " + leadActor);
    }
}

class TVShow extends MediaContent {
    int seasons;

    public TVShow(String title, int releaseYear, int seasons)
    {
        super(title, releaseYear);
        this.seasons = seasons;
    }

    
    public void displayInfo()
    {
        super.displayInfo();
        System.out.println("Type: TV Show" + 
                          "\nSeasons: " + seasons);
    }
}
