package com.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.main.entities.BookIssue;

@Repository
public interface MyLibraryRepository extends JpaRepository<BookIssue,Integer> {

}
