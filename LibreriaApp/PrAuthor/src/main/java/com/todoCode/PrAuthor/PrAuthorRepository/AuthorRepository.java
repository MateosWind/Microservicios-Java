package com.todoCode.PrAuthor.PrAuthorRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.todoCode.PrAuthor.PrAuthorEntity.AuthorEntity;

public interface AuthorRepository  extends JpaRepository<AuthorEntity,Long>{

}
