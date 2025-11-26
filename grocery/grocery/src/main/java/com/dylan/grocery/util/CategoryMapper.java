package com.dylan.grocery.util;

import com.dylan.grocery.dto.category.response.CategoryResponse;
import com.dylan.grocery.model.Category;

public class CategoryMapper {
    
    public static CategoryResponse toDto(Category category){
        if(category == null) return null;
        return new CategoryResponse(
            category.getName(),
            category.getDescription()
        );
    }
}
