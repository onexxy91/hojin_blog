package com.example.demo.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Board;

@Repository
public interface BoardRepository extends JpaRepository<Board, Integer>{
	
	Page<Board> findAll(Pageable page);
	
	List<Board> findAllByTitleContaining(String title, Pageable page);
	
	Page<Board> findAllByCategoryId(int category_id, Pageable page);
}
  
   