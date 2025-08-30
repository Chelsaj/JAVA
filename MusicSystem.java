import javax.swing.JOptionPane;

public class MusicSystem {
    public static void main(String[] args){
        Music[] musicItem = new Music[3]; 
        musicItem[0] = new Music("Formation", 2016, "Beyoncé");
        musicItem[1] = new Album("Midnights", 2022, "Taylor Swift", 13);
        musicItem[2]= new Music("Blinding Lights", 2019, "The Weeknd");

        String option = JOptionPane.showInputDialog(null, "Enter a title to view details about a specific music item.");

        if (option != null && option.trim().isEmpty()){
            JOptionPane.showMessageDialog(null, "Empty input provided.Displaying all music items.");
            displayAllMusicItems(musicItem);
            return;
        }
        boolean validTitle = false;
        if(option != null){
            String upperoption = option.toUpperCase();

            switch (upperoption)
            {
                case "FORMATION":
                    musicItem[0].popupDetails();  
                    validTitle = true;
                    break;  
                case "MIDNIGHTS":
                    musicItem[1].popupDetails();  
                    validTitle = true;
                    break;  
                case "BLINDING LIGHTS":
                    musicItem[2].popupDetails();  
                    validTitle = true;
                    break;  
                default:
                    JOptionPane.showMessageDialog(null, "Data for " + option + " is not available");
                    break;
            }
        }
        if(!validTitle){
            String resposne = JOptionPane.showInputDialog
                    (null, "Would you like to see information for all music items? (yes/no)", "Yes");

            if (resposne != null && resposne.equalsIgnoreCase("yes")){
                displayAllMusicItems(musicItem);
                return;
            }
        }else {
            String resposne = JOptionPane.showInputDialog
                (null, "Would you like to see information for all music items? (yes/no)", "Yes");
            
                if (resposne != null && resposne.equalsIgnoreCase("yes")){
                displayAllMusicItems(musicItem);

            }
        }
    }

        private static void displayAllMusicItems(Music[] musicItem) {
            System.out.println("Here is the data for all music content items:");

            for(int i = 0; i < musicItem.length; i++){
                System.out.println("Music Item " +(i + 1) + ":");
                musicItem[i].displayInfo();
            }
        }
}
    


class MusicStore{
    String title;
    int releaseYear;

    public MusicStore(String title, int releaseYear){
        this.title = title;
        this.releaseYear = releaseYear;
    }
    public void displayInfo(){
        System.out.println("Title:" + title.toUpperCase() + "\nRelease Year: " + releaseYear);
    }
    public void popupDetails(){
        JOptionPane.showMessageDialog(null, "You selected " + title.toUpperCase() +
                "\nRelease Year: " + releaseYear);
    }

}

class Music extends MusicStore{
    String artist;

    public Music(String title, int releaseYear, String artist){
        super(title, releaseYear);
        this.artist = artist;
    }
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Type: Song" + "\nArtist: " + artist);
    }
    public void popupDetails(){
        JOptionPane.showMessageDialog(null, title.toUpperCase() + "\nRelease Year: " + releaseYear + "\nType: Song" +"\nArtist: " + artist);
    }

}

class Album extends Music {
    int trackNumber;

    public Album(String title, int releaseYear, String artist, int trackNumber){
        super(title, releaseYear, artist);
        this.trackNumber = trackNumber;
    }
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Type: Album" + "\nTracks: " + trackNumber);
    }
    public void popupDetails(){
        JOptionPane.showMessageDialog(null, title.toUpperCase() + "\nRelease Year: " + releaseYear + "\nType: Album" +"\nArtist: " + artist + "\nTracks: " + trackNumber);
    }
}