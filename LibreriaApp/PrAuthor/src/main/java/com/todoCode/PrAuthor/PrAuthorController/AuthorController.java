package com.todoCode.PrAuthor.PrAuthorController;

import com.todoCode.PrAuthor.PrAuthorEntity.AuthorEntity;
import com.todoCode.PrAuthor.PrAuthorRepository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/authors")
@RequiredArgsConstructor
public class AuthorController {

	@Autowired
	private  AuthorRepository repo;

	/* crear autor */
	@PostMapping("/create")
	@ResponseStatus(HttpStatus.CREATED)
	public AuthorEntity create(@RequestBody AuthorEntity a) {
		return repo.save(a); }

	/* buscar autor */
	@GetMapping("/{id}")
	public AuthorEntity get(@PathVariable Long id) {
		return repo.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
	}

	/* agregar un ISBN a la lista de un autor */
	@PutMapping("/{id}/books/{isbn}")
	public AuthorEntity addBook(@PathVariable Long id, @PathVariable String isbn) {
		AuthorEntity a = repo.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		if (!a.getBookIsbns().contains(isbn)) a.getBookIsbns().add(isbn);
		return repo.save(a);
	}
}

