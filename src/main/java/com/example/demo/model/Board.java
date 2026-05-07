package com.example.demo.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import lombok.Data;
import lombok.ToString;

@Entity
@Data
@Table(name="tb_board")
public class Board {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int no;
	@Column
	private String title;
	@Column 
	private String content;
	@Column
	private String image;
	@Column
	private String creatDateTime;
	@Column(name = "category_id")
	private int categoryId;
	
	@ManyToOne
	@JoinColumn(name="category_id", insertable = false, updatable = false)
	private Category category;
}
