package com.blog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.model.Catagery;

public interface CatageryRepo extends JpaRepository<Catagery, Integer> {

}
