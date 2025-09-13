package com.todoCode.PrBooks.PrBooksController;

import com.todoCode.PrBooks.PrBooksEntity.CreateBookRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import com.todoCode.PrBooks.PrBooksEntity.Book;
import com.todoCode.PrBooks.PrBooksInterfaceAuthor.AuthorClient;
import com.todoCode.PrBooks.PrBooksRepository.BookRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

	@Autowired
	private  BookRepository repo;
	@Autowired
	private  AuthorClient   authorClient;

	/* ---------- registrar libro ---------- */
	@Transactional
	public Book register(CreateBookRequest req) {

		if (repo.existsById(req.isbn()))
			throw new DuplicateKeyException("ISBN ya existe");

		// 1) validar que cada autor existe (404 → FeignException)
		req.authorIds().forEach(authorClient::getAuthor);

		// 2) persistir libro
		Book book = new Book();
		book.setSbn(req.isbn());
		book.setTitle(req.title());
		book.setPublicationYear(req.publicationYear());
		book.setDescription(req.description());
		book.getAuthorIds().addAll(req.authorIds());
		repo.save(book);

		// 3) notificar a cada autor su nuevo ISBN
		req.authorIds().forEach(id -> authorClient.addBookToAuthor(id, req.isbn()));

		return book;
	}

	/* ---------- listar libros por autor ---------- */
	@Transactional
	public List<Book> listByAuthor(Long authorId) {
		return repo.findByAuthorIdsContains(authorId);
	}
}

