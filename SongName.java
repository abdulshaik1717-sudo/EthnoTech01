import java.util.*;
public class SongName {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        ArrayList<String> playlist=new ArrayList<>();
        System.out.print("First song:");
        String first = s.nextLine();
        playlist.add(first);
        System.out.print("Second song:");
        String second = s.nextLine();
        playlist.add(second);
        System.out.print("Third song:");
        String third = s.nextLine();
        playlist.add(third);
        System.out.println("\nPlaylist Songs:");
        for (String song:playlist) {
            System.out.println(song);
        }
        s.close();
    }
}