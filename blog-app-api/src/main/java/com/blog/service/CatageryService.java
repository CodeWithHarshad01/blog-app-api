package com.blog.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blog.paylods.CatageryDto;

@Service
public interface CatageryService {

	public CatageryDto createCatagery(CatageryDto catageryDto);
	public CatageryDto updateCatagery(CatageryDto catagery,Integer catageryId);
	public CatageryDto getCatageryById(Integer catageryId);
	public List<CatageryDto> getAllCatagery();
	public void deleteCatagery(Integer catageryId);
	
}
