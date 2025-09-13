package com.todoCode.PrBooks.PrBooksEntity;

import org.hibernate.annotations.processing.Pattern;


import java.util.List;

public record CreateBookRequest(@Pattern String isbn,
                                String title,
                                Integer publicationYear,
                                String description,
                                List<Long> authorIds) {
}
