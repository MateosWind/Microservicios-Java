package com.todoCode.PrAuthor.PrAuthorEntity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "authors")
public class AuthorEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String fullName;
	private LocalDate birthDate;
	private String nationality;
	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name = "author_books",
			joinColumns = @JoinColumn(name = "author_id"))
	@Column(name = "book_isbn")
	private List<String> bookIsbns = new ArrayList<>();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public List<String> getBookIsbns() {
		return bookIsbns;
	}

	public void setBookIsbns(List<String> bookIsbns) {
		this.bookIsbns = bookIsbns;
	}

	public AuthorEntity() {
	}

	public AuthorEntity(Long id, String fullName, LocalDate birthDate, String nationality, List<String> bookIsbns) {
		this.id = id;
		this.fullName = fullName;
		this.birthDate = birthDate;
		this.nationality = nationality;
		this.bookIsbns = bookIsbns;
	}
}
