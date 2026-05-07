package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Data
@Table(name="tb_category")
public class Category {
	
	@Id
	private int categoryId;
	@Column
	private String categoryName;
	
	@OneToMany(mappedBy = "category")
	private List<Board> boards = new ArrayList<>();
}
