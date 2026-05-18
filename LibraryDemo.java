import java.util.ArrayList;

public class LibraryDemo {
    
    public static void main(String[] args) {
        // Create library system
        LibrarySystem library = new LibrarySystem();

        // Create members
        System.out.println("----- Create members -----");
        Member nick = new Member("1","Nick");
        Member autumn = new Member("2","Autumn");
        System.out.println("\n");

        // Add members to library
        System.out.println("----- Add members -----");
        library.addMember("1",nick);
        library.addMember("2", autumn);
        System.out.println("\n");

        // Create item to library system
        System.out.println("----- Create item -----");
        Book theRoad = new Book("3123","The Road","Malie Melloy","Dystopian","350");
        System.out.println("\n");

        // Add item
        System.out.println("----- Add item -----");
        library.addItem("3123", theRoad);
        System.out.println("\n");

        // Borrow item
        System.out.println("----- Borrow item -----");
        try {
            library.borrowItem("1", "3123");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("\n");

        // Return Item
        System.out.println("----- Return item -----");
        try {  
            library.returnItem("1", "3123");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("\n");

        // Borrow again 
        System.out.println("----- Borrow item again -----");
        try {
            library.borrowItem("1", "3123");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("\n");

        // Attempt to borrow that will fail on purpose
        System.out.println("----- Attempted to borrow will fail -----");
        try {
            library.borrowItem("2", "3123");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        ArrayList<LibraryItem> co = new ArrayList<>(nick.getCheckedOut());
        System.out.println("\n----- Checked Out -----");
        for (LibraryItem elem : co) {
            String count = elem.getDetails();
            System.out.println(count);
        }
    }   
}
