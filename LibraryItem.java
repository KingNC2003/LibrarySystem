public abstract class LibraryItem {

    // Decalre variables
    String title;
    String itemID;
    boolean availability;

    // Constructor
    public LibraryItem(String itemID, String title) {
        this.itemID = itemID;
        this.title = title;
        availability=true;
    }

    public abstract String getDetails();

    public String getTitle(){
        return title;
    }

    public String getID(){
        return itemID;
    }

    public boolean getAvail(){
        return availability;
    }


    public void checkOut(String itemID){
        availability=false;
    }
    
    public void checkIn(String itemID){
        availability=true;
    }
}
