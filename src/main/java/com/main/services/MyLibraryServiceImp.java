package com.main.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.main.entities.BookIssue;
import com.main.repositories.MyLibraryRepository;

@Service
public class MyLibraryServiceImp implements MyLibraryService {
	
	@Autowired
	private MyLibraryRepository mylibraryrepository;

	@Override
	public BookIssue createBookIssue(BookIssue bookissue) {	
		return mylibraryrepository.save(bookissue);
	}

	@Override
	public List<BookIssue> getAllBookIssues() {
		return mylibraryrepository.findAll(Sort.by("id"));
	}

	@Override
	public Optional<BookIssue> getBookIssueById(int id) {
		
		return mylibraryrepository.findById(id);
	}

	@Override
	public BookIssue updateBookIssue(int bookissueid, BookIssue bookissue) {
		
		BookIssue existingBookIssue = mylibraryrepository.findById(bookissueid).orElse(null);
		if(existingBookIssue!=null) {
			bookissue.setId(bookissueid);
			return mylibraryrepository.save(bookissue);
		}else {
			throw new RuntimeException("Blog not found with ID: "+bookissueid);
		}
		
	}

	@Override
	public void deleteBookIssue(int bookissueid) {
		mylibraryrepository.deleteById(bookissueid);
	}

}
