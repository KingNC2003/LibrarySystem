import java.util.*;

public class LibrarySystem {

   private final HashMap<String, LibraryItem> library;
   private final HashMap<String, Member> members;

    public LibrarySystem(){
        library= new HashMap<>();
        members= new HashMap<>();
    }

    public void addItem(String ID, LibraryItem item){
        library.put(ID,item);
        System.out.println("Item Added");
    }

    public void addMember(String ID, Member name){
        members.put(ID,name);
        System.out.println("Member Added");
    }

    public void borrowItem(String memberID, String itemID) throws Exception{
        Member member  = members.get(memberID);
        LibraryItem item = library.get(itemID);

        if (!item.getAvail()){
            throw new Exception("Item is not available");
        }else {member.borrowItem(item);
            item.checkOut(itemID);
            System.out.println("Item: "+ item.getTitle() + ", Borrowed");}
            System.out.println(item.getDetails());
    }

    public void returnItem(String memberID, String itemID) throws Exception{
        Member member  = members.get(memberID);
        LibraryItem item = library.get(itemID);
         
        if (item.getAvail()){
            throw new Exception("Item is already returned");
        } else {member.returnItem(item);
            item.checkIn(itemID);
            System.out.println("Item: "+ item.getTitle() + ", Returned");}
    }
}