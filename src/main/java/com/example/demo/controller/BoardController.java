package com.example.demo.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.example.demo.model.Board;
import com.example.demo.model.Category;
import com.example.demo.service.BoardService;
import com.example.demo.service.CategoryService;

import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class BoardController {
	@Autowired
	private BoardService boardService;
	@Autowired
	private CategoryService categoryService;
	
	@Value("${file.download.dir}")
	private String fileDir;
	
	
	@PostMapping("/board")
	public String uploadBoard(Model model, Board board, @RequestPart MultipartFile files) {
		log.info(board.toString());
		log.info("image" + files.getOriginalFilename());
		
		OutputStream out = null;
		PrintWriter printWriter = null;
		
		try {
			String fileName = files.getOriginalFilename();
			byte [] bytes = files.getBytes();
			
			//이미지 경로 생성
            String path = fileDir;// fileDir는 전역 변수라 그냥 이미지 경로 설정해주면 된다.
            String ckUploadPath = path + fileName;
            File folder = new File(path);
            
            if(!folder.exists()){
                try{
                    folder.mkdirs(); // 폴더 생성
                }catch(Exception e){
                    e.getStackTrace();
                }
            }
            
            out = new FileOutputStream(new File(ckUploadPath));
            out.write(bytes);
            out.flush(); 
            
            board.setImage(fileName);
            
            //현재시간
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String formatedNow = now.format(formatter);
            board.setCreatDateTime(formatedNow);
            
            boardService.save(board);
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			if (out != null) {
				try {
					out.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}}
		}
		return "redirect:/";
	}
	 
	@GetMapping("/board/detail/{id}")
	public String boardDetail(@PathVariable String id, Model model) {
		Board board = new Board();
		
		board = boardService.findbyId(id);
		
		//System.out.println(board.toString());
		
		model.addAttribute("board", board);
		
		return "board/detail";
	}
	
	@GetMapping("/board/create/{id}")
	public String boardCreate(Model model, @PathVariable String id) {
		
		if (id.equals("7811")) {
			Board board = new Board();
			List<Category> categoryList = new ArrayList<Category>();
			categoryList = categoryService.findAll();
			
			model.addAttribute("categoryList", categoryList);
			model.addAttribute("board", board);
			
			return "board/create";
		}else {
			return "redirect:/";
		}
	
	}
	
	
	@PostMapping("/board/image/upload")
	public void uploadImage(HttpServletRequest request,
            HttpServletResponse res, MultipartHttpServletRequest multiFile
            , @RequestParam MultipartFile upload) {
		
		log.info("-/board/image/upload", upload.getOriginalFilename());
		OutputStream out = null;
		PrintWriter printWriter = null;
		 
		 res.setCharacterEncoding("utf-8");
	     res.setContentType("text/html;charset=utf-8");
	        
		try {
			String fileName = upload.getOriginalFilename();
			byte [] bytes = upload.getBytes();
			
			  //이미지 경로 생성
            String path = fileDir;// fileDir는 전역 변수라 그냥 이미지 경로 설정해주면 된다.
            String ckUploadPath = path + fileName;
            File folder = new File(path);
            
            if(!folder.exists()){
                try{
                    folder.mkdirs(); // 폴더 생성
                }catch(Exception e){
                    e.getStackTrace();
                }
            }
            
            out = new FileOutputStream(new File(ckUploadPath));
            
            out.write(bytes);
            
            out.flush(); 
            
            String callback = request.getParameter("CKEditorFuncNum");
            printWriter = res.getWriter();
            String fileUrl = "/board/image/" + fileName;  // 작성화면
            
        // 업로드시 메시지 출력
          printWriter.println("{\"filename\" : \""+fileName+"\", \"uploaded\" : 1, \"url\":\""+fileUrl+"\"}");
          printWriter.flush();
            
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			//return "fail";
		}finally {
			try {
				if(out != null) {out.close();}				
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		//return "success";
	}
	
	@GetMapping("/board/image/{fileName}")
	public ResponseEntity<byte[]> showImage(@PathVariable String fileName) throws IOException {
		
		InputStream imageStream = new FileInputStream(fileDir + fileName);
		byte[] imageByteArray = IOUtils.toByteArray(imageStream);
		
		imageStream.close();
		
		return new ResponseEntity<byte[]>(imageByteArray, HttpStatus.OK);
	}
	
}
