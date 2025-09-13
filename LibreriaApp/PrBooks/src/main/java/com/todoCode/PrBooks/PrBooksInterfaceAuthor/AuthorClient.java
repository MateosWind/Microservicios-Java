package com.todoCode.PrBooks.PrBooksInterfaceAuthor;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.todoCode.PrBooks.PrBooksEntity.Author;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(
		name = "authorClient",
		url  = "${author-service.base-url}",
		path = "/authors")
public interface AuthorClient {

	@GetMapping("/{id}")
	Author getAuthor(@PathVariable Long id);

	/* actualizar la lista de libros del autor */
	@PutMapping("/{id}/books/{isbn}")
	void addBookToAuthor(@PathVariable Long id, @PathVariable String isbn);
}
