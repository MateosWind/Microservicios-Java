package com.todoCode.PrBooks.PrBooksEntity;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Author {
	 private Long id;
	    private String fullName;
	    private LocalDate birthDate;
	    private String nationality;
}
