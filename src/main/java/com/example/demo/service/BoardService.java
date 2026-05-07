package com.example.demo.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.model.Board;
import com.example.demo.repository.BoardRepository;

@Service
public class BoardService {
	@Autowired
	private BoardRepository repository;
	
	
	public List<Board> findByAll() {
		
		return repository.findAll();
	}
	public Board findbyId(String id) {
		
		return repository.findById(Integer.parseInt(id)).get();
	
	}
	
	public void save(Board board) {
		repository.save(board);
	}
	
	@Transactional
	public Page<Board> findAll(Pageable page) {
		return repository.findAll(page);
	}
	@Transactional
	public List<Board> findByTitle(String title, Pageable page) {
		return repository.findAllByTitleContaining(title, page);
	}

	public Page<Board> findAllbyCategoryId(String category, Pageable page) {
		int categoryId = Integer.parseInt(category);
		return repository.findAllByCategoryId(categoryId, page);
	}
}
