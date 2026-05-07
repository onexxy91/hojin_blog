package com.example.demo.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Data
@Table(name="tb_file")
public class File {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int fileId;
	@Column
	private String filePath;
	@Column 
	private String fileExt;
}
