package com.blog.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.blog.exceptions.ResourceNOtFoundException;
import com.blog.model.Catagery;
import com.blog.paylods.CatageryDto;
import com.blog.repositories.CatageryRepo;
import com.blog.service.CatageryService;
@Repository
public class CatageryServiceImpl implements CatageryService {

	@Autowired
	private CatageryRepo catageryRepo;
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public CatageryDto createCatagery(CatageryDto catageryDto) {
		Catagery catagery = this.CatageryDtoToCatagery(catageryDto);
		Catagery saveCatagery = catageryRepo.save(catagery);
		return this.CatageryToCatageryDto(saveCatagery);

	}

	@Override
	public CatageryDto updateCatagery(CatageryDto catageryDto, Integer catageryId) {
		Catagery catagery2 = catageryRepo.findById(catageryId)
				.orElseThrow(() -> new ResourceNOtFoundException("catagery", "catageryId", catageryId));

		catagery2.setCatageryTitle(catageryDto.getCatageryTitle());
		catagery2.setCatageryDescription(catageryDto.getCatageryDescription());
		Catagery updatedCatagery = catageryRepo.save(catagery2);
		CatageryDto catageryToCatageryDto = CatageryToCatageryDto(updatedCatagery);
		return catageryToCatageryDto;
	}

	@Override
	public CatageryDto getCatageryById(Integer catageryId) {
		Catagery catagery = catageryRepo.findById(catageryId)
				.orElseThrow(() -> new ResourceNOtFoundException("catagery", "catageryId", catageryId));

		return CatageryToCatageryDto(catagery);
	}

	@Override
	public List<CatageryDto> getAllCatagery() {

		List<Catagery> list = catageryRepo.findAll();
		List<CatageryDto> collect = list.stream().map(catagery -> this.CatageryToCatageryDto(catagery))
				.collect(Collectors.toList());
		return collect;
	}

	@Override
	public void deleteCatagery(Integer catageryId) {
		Catagery catagery = catageryRepo.findById(catageryId)
				.orElseThrow(() -> new ResourceNOtFoundException("catagery", "catageryId", catageryId));
		catageryRepo.delete(catagery);
	}

	// convert CatageryDto to Catagery
	private Catagery CatageryDtoToCatagery(CatageryDto catageryDto) {
		Catagery catagery = this.modelMapper.map(catageryDto, Catagery.class);
		return catagery;
	}

	// convert Catagery to CatageryDto
	public CatageryDto CatageryToCatageryDto(Catagery catagery) {
		CatageryDto catageryDto = this.modelMapper.map(catagery, CatageryDto.class);
		return catageryDto;

	}

}
