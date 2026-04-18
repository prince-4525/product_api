package com.spring.restapi.service;

import com.spring.restapi.dto.CategoryDTO;
import com.spring.restapi.entity.Category;
import com.spring.restapi.mapper.CategoryMapper;
import com.spring.restapi.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CategoryService {

    private CategoryRepository categoryRepository;

     //create category

    public CategoryDTO createCategory(CategoryDTO categoryDTO){

       Category category = CategoryMapper.toCategoryEntity(categoryDTO);
       category = categoryRepository.save(category);
      return CategoryMapper.tocategoryDTO(category);
    }

    //get all category
    //get category by id
    // delete category



}
