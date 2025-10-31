package com.main.services;

import java.util.List;
import java.util.Optional;
import com.main.entities.BookIssue;


public interface MyLibraryService {

	public BookIssue createBookIssue(BookIssue bookissue);
	
	public List<BookIssue> getAllBookIssues();
	
	public Optional<BookIssue> getBookIssueById(int bookissueid);
	
	public BookIssue updateBookIssue(int bookissueid,BookIssue bookissue);
	
	public void deleteBookIssue(int bookissueid);
	
	
}
