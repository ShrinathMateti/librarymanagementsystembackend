package com.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.main.entities.BookIssue;
import com.main.services.MyLibraryService;

@RestController
public class MyLibraryController {
	
	@Autowired
	private MyLibraryService mylibraryService;

	@GetMapping("/")
	public String home() {
		return "<h1>Welcome to Library Management System</h1>";
	}
	
	@PostMapping("/bookissue")
	public BookIssue createBookIssue(@RequestBody BookIssue bookissue) {
		return mylibraryService.createBookIssue(bookissue);
	}
	
	@GetMapping("/bookissues")
	public List<BookIssue> bookissue() {
		return mylibraryService.getAllBookIssues();
	}
	
	@GetMapping("/bookissue/{bookId}")
	public ResponseEntity<BookIssue> getBlog(@PathVariable int bookId){
		BookIssue bookissue = mylibraryService.getBookIssueById(bookId).orElse(null);
		if(bookissue !=null) {
			return ResponseEntity.ok().body(bookissue);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PutMapping("/bookissue/{bookId}")
	public ResponseEntity<BookIssue> updateBlog(@PathVariable int bookId,@RequestBody BookIssue bookissue ){
		 BookIssue upBookIssue = mylibraryService.updateBookIssue(bookId,bookissue);
		if(upBookIssue!=null) {
			return ResponseEntity.ok().body(upBookIssue);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/bookissue/{bookId}")
	public ResponseEntity<Void> deleteBlog(@PathVariable int bookId){
	    mylibraryService.deleteBookIssue(bookId);
		return ResponseEntity.noContent().build();
	}
	
	
}
