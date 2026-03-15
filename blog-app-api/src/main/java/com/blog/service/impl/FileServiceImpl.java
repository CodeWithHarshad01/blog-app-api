package com.blog.service.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.blog.service.FileService;
@Service
public class FileServiceImpl implements FileService {

	@Override
	public String uploadImage(String path, MultipartFile file) throws IOException {
		//file name
		String filename = file.getOriginalFilename();
		
		//random name generator file
		String string = UUID.randomUUID().toString();
		String concat = string.concat(filename.substring(filename.lastIndexOf(".")));
		
		//full path
		String filePath=path + File.separator +concat;
		
		//create folder if not created
		File f=new File(path);
		if (!f.exists()) {
			f.mkdir();
		}
		
		//file copy
		Files.copy(file.getInputStream(),Paths.get(filePath));
		return concat;
	}

	@Override
	public InputStream getResource(String path, String imageName) throws FileNotFoundException {
	String fullPath=	path + File.separator + imageName;
	InputStream is=new FileInputStream(fullPath);
		return is;
	}

}
