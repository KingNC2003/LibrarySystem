import java.util.*;
public class Member {
    
    // Declare variables
    private final String name;
    private final String memberID;
    private final ArrayList<LibraryItem> borrowedItems;

    // Constructor 
    public Member(String memberID, String name){
        this.name = name;
        this.memberID = memberID;
        borrowedItems = new ArrayList<>();
        System.out.println("Member created");
    }

    public String getName(){
        return name;
    }

    public String getID(){
        return memberID;
    }

    public ArrayList<LibraryItem> getCheckedOut(){
        return borrowedItems;
    }

    public void borrowItem(LibraryItem item){
        borrowedItems.add(item);
    }

    public void returnItem(LibraryItem item){
        borrowedItems.remove(item);
    }

}
