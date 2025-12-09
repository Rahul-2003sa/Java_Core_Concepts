package abc;

class Book{
	String title;
	String author;
	Double price=200.00;
	Book(String title,String author,Double price){
		this.title=title;
		this.author=author;
		this.price=price;
	}
	Book(String title,String author){
		this.title=title;
		this.author=author;
		
	}
	void display() {
		System.out.println("The title of the book is ::"+title+"and author is:"+author+"and price is"+price);
	}
}
public class Demo1 {
	public static void main(String args[]) {
		Book b1=new Book("C++","jamesbond",4654.76);
		Book b2=new Book("java","Alex");
		b1.display();
		b2.display();
	}
}
