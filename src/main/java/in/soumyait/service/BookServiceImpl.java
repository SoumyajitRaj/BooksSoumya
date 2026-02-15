package in.soumyait.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.soumyait.entity.Book;
import in.soumyait.repo.BookRepository;

@Service
public class BookServiceImpl implements BookService {
	private BookRepository repository;
	@Autowired
	public BookServiceImpl(BookRepository repository) {
		this.repository=repository;
	}

	@Override
	public String upsertBook(Book book) {
		Integer bookId=book.getBookId();
		System.out.println(book);
		Book save=repository.save(book);
		System.out.println(book);
		if(bookId==null) {
			return "Record Inserted";
		}
		else {
			return "Record Updated";
		}
		
	}

	@Override
	public List<Book> getAllBooks() {
		
		return repository.findAll();
		
	}

	@Override
	public String deleteBook(Integer bookId) {
		
		repository.deleteById(bookId);
		return "Book Deleted";
	}

}
