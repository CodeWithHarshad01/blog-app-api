package com.blog.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.paylods.ApiResponce;
import com.blog.paylods.CatageryDto;
import com.blog.service.CatageryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/catagery")
public class CatageryController {

	@Autowired
	private CatageryService catageryService;

//create category 
	@PostMapping("/createCatagery")
	public ResponseEntity<CatageryDto> createCatagery(@Valid @RequestBody CatageryDto catageryDto) {

		CatageryDto catagery = catageryService.createCatagery(catageryDto);
		return new ResponseEntity<>(catagery, HttpStatus.CREATED);
	}

//update category	
	@PutMapping("/updateCatagery/{catageryId}")
	public ResponseEntity<CatageryDto> updateCatagery(@Valid @RequestBody CatageryDto catageryDto,
			@PathVariable Integer catageryId) {

		CatageryDto updateCatagery = catageryService.updateCatagery(catageryDto, catageryId);
		return new ResponseEntity<>(updateCatagery, HttpStatus.OK);

	}

//get category by id
	@GetMapping("/getCatageryById/{catageryId}")
	public ResponseEntity<CatageryDto> getCatageryById(@PathVariable Integer catageryId) {

		CatageryDto catageryById = catageryService.getCatageryById(catageryId);
		return new ResponseEntity<>(catageryById, HttpStatus.OK);
	}

//get All category
	@GetMapping("/getAllCatagery")
	public List<CatageryDto> getAllCatagery() {

		List<CatageryDto> allCatagery = catageryService.getAllCatagery();
		return allCatagery;
	}

//delete category
	@DeleteMapping("/deleteCatagery/{catageryId}")
	public ResponseEntity<ApiResponce> deleteCatagery(@PathVariable Integer catageryId) {

		catageryService.deleteCatagery(catageryId);
		return new ResponseEntity<ApiResponce>(new ApiResponce("Catagery deleted succesfully", true), HttpStatus.OK);
	}
}
