public class Book extends LibraryItem{
    
    // Declare variables
    private final String author;
    private final String genre;
    private final String pageCount;

    // Constructor
    public Book(String itemID, String title,String author, String genre, String pageCount){
        super(itemID,title);
        this.author=author;
        this.genre=genre;
        this.pageCount=pageCount;
        System.out.println("Item Created");
    }

    // Get details 
    @Override
    public String getDetails(){
        return "ID: "+ getID() + " Title: "+ getTitle() + " Author: "+ author +" Genre: "+ genre +" Page count: "+ pageCount;
    }
    
}
