package com.example.BookManagement.BookManagement.DTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BookDto {
        private Long id;

        @NotBlank(message = "Title is required")
        private String title;

        @NotBlank(message = "Author is required")
        private String author;

        @NotNull(message = "Year published is required")
        private Integer yearPublished;


        public BookDto() {}


        public BookDto(String title, String author, Integer yearPublished) {
            this.title = title;
            this.author = author;
            this.yearPublished = yearPublished;
        }


        public BookDto(Long id, String title, String author, Integer yearPublished) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.yearPublished = yearPublished;
        }


        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getAuthor() {
            return author;
        }

        public void setAuthor(String author) {
            this.author = author;
        }

        public Integer getYearPublished() {
            return yearPublished;
        }

        public void setYearPublished(Integer yearPublished) {
            this.yearPublished = yearPublished;
        }

        @Override
        public String toString() {
            return "BookDto{" +
                    "id=" + id +
                    ", title='" + title + '\'' +
                    ", author='" + author + '\'' +
                    ", yearPublished=" + yearPublished +
                    '}';
        }
}
