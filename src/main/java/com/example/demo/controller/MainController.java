package com.example.demo.controller;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.model.Board;
import com.example.demo.model.Category;
import com.example.demo.service.BoardService;
import com.example.demo.service.CategoryService;

import lombok.extern.slf4j.Slf4j;
 
@Controller
@Slf4j
public class MainController {
	@Autowired
	private BoardService boardService;
	@Autowired
	private CategoryService categoryService;
	
	@GetMapping("/")
	public String mainView(Model model, String search, String category,
									@PageableDefault(size=8, page=0, sort="creatDateTime", direction = Sort.Direction.DESC) Pageable page) {
		log.info("- get  /" + search + " ");
		
		Page<Board> boardListforPage = null;
		List<Board> boardList = null;
		
		if (search != null) {
			boardList = boardService.findByTitle(search, page);
			
			int pages = boardList.size()/8;
			System.out.println(pages);
			
			//System.out.println(boardList.get(0).toString());
			
			model.addAttribute("boardList", boardList);
			model.addAttribute("pages", pages);
			
			return "main/index";
			
		}else if (category != null){
			boardListforPage = boardService.findAllbyCategoryId(category, page);
			
			int pages = boardListforPage.getTotalPages();
			
			System.out.println(pages);
			System.out.println("1111 " + boardListforPage.getSize());
			
			model.addAttribute("boardList", boardListforPage);
			model.addAttribute("pages", pages);
			
			return "main/index";
		}
		else {
			boardListforPage = boardService.findAll(page);

			int pages = boardListforPage.getTotalPages();
			
			
			model.addAttribute("boardList", boardListforPage);
			model.addAttribute("pages", pages);
			
			return "main/index";
		}
		
	
	}
}
