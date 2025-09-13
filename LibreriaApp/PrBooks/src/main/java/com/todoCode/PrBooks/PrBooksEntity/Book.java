package com.todoCode.PrBooks.PrBooksEntity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Table(name = "books")
@Entity
public class Book {
	
	@Id
	private String sbn;
	private String title;
	private Integer publicationYear;
	private String description;
	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name = "book_author_ids",
			joinColumns = @JoinColumn(name = "book_isbn"))
	@Column(name = "author_id")
	private List<Long> authorIds = new ArrayList<>();

	public Book() {

	}


	public String getSbn() {
		return sbn;
	}

	public void setSbn(String sbn) {
		this.sbn = sbn;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Integer getPublicationYear() {
		return publicationYear;
	}

	public void setPublicationYear(Integer publicationYear) {
		this.publicationYear = publicationYear;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public List<Long> getAuthorIds() {
		return authorIds;
	}

	public void setAuthorIds(List<Long> authorIds) {
		this.authorIds = authorIds;
	}

	public Book(String sbn, String title, Integer publicationYear, String description, List<Long> authorIds) {
		this.sbn = sbn;
		this.title = title;
		this.publicationYear = publicationYear;
		this.description = description;
		this.authorIds = authorIds;
	}
}
