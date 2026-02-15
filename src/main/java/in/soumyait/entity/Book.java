package in.soumyait.entity;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="BOOK_DTLS")
public class Book {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	@Column(name="BOOk_ID")
	private Integer bookId;
	
	
	@Column(name="BOOK_NAME")
	private String bookName;
	
	
	@Column(name="BOOK_PRICE")
	private Double bookPrice;
	

}
