package in.soumyait.service;

import java.util.List;

import in.soumyait.entity.Book;

public interface BookService {
	public String upsertBook(Book book);
	public List<Book> getAllBooks();
	//public String updateBook(Book book);
	public String deleteBook(Integer bookId);

}
