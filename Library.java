package LibraryManagement;

import java.util.ArrayList;
import java.util.List;

public class Library {
	private List<Book> books=new ArrayList<Book>();
	
	 public void addBook(Book book) {
		 books.add(book);
		 
	 }
	 public void viewBook() {
		 for (Book book : books) {
			 System.out.println("author name: "+book.getAuthor()+" " +"book title is :"+book.getTitle()
			 +" book copies: "+ book.getCopiesavl());
			
		}
		 
	 }
	 public void borrowbook(String title ) {
		 for (Book book : books) {
			 if(book.getTitle().equals(title)) {
				 if(book.getCopiesavl()>0) {
					 book.setCopiesavl(book.getCopiesavl()-1);
					 System.out.println("brrowed succesfully");
				 }else
				 System.out.println(" copies are not available");
			 }
			return;
			
		}
		 
	 }
	  public void returnbook(String title) {
		  for (Book book : books) {
				 if(book.getTitle().equals(title)) {
					 book.setCopiesavl(book.getCopiesavl()+1);
					 System.out.println("you succesfully returned the book");
					 return;
				 }
		  
	  }
		  }
	  public void  searchbook(String Title) {
		  for (Book book : books) {
			  if(book.getTitle().equalsIgnoreCase(Title)) {
				  System.out.println(" book is found "+book.getTitle()+" "+" author is "+book.getAuthor());
			  } else{
				  
		  System.out.println("book is not found");
		  }
		  
	  }

}
}
