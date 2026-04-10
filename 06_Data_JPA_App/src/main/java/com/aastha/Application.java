package com.aastha;

import com.aastha.entity.Book;
import com.aastha.repo.BookRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {

		ConfigurableApplicationContext context =SpringApplication.run(Application.class, args);
		BookRepository bean=context.getBean(BookRepository.class);

		Book b=new Book();
		b.setBookId(103);
		b.setBookName("AWS");
		b.setBookPrice(2500);
		bean.save(b); //upsert
	}

}
