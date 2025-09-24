package in.nit.service.IMPL;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.nit.Model.Category;
import in.nit.Model.Payload.CategoryDto;
import in.nit.repo.CategoryRepo;
import in.nit.service.Rest.Exception.ProducCustome_Exception;

/*
    By using that model mapper we can save our data like
    CategoryDto to category  and category to CategoryDto,
    u have to add that dependencys of model mapper
 
*/

@Service
public class CategoryServiceIMPL {

	@Autowired
	private CategoryRepo catRepo;

	@Autowired
	private ModelMapper mapper;

	
	
	public CategoryDto create(CategoryDto dto) {
		// CatDto to Cat
		Category categoryMap = mapper.map(dto, Category.class);
		Category save = catRepo.save(categoryMap);

		// Cat to CatDto
		CategoryDto categoryDtoo = mapper.map(save, CategoryDto.class);
		return categoryDtoo;
	}

	
	
	public CategoryDto updateCategory(CategoryDto dto, int id) {
		
		Category findCat = catRepo.findById(id).orElseThrow(() -> new ProducCustome_Exception("Category id Not Found"));

		
			//findCat.setCategoryId(dto.getCategoryId());  // u cant update id show error if u try
			findCat.setCatTitle(dto.getCatTitle());

			Category save = catRepo.save(findCat);
			CategoryDto cateDto = mapper.map(save, CategoryDto.class);
            return cateDto;
	}

	
	
	
	public void deleteCategory(int id) {
		Category findCat = catRepo.findById(id).orElseThrow(() -> new ProducCustome_Exception("Category id Not Found"));
		catRepo.delete(findCat);
	}

	
	
	public CategoryDto getCategory(int id) {
		Category findCat = catRepo.findById(id).orElseThrow(() -> new ProducCustome_Exception("Category id Not Found"));
		return  this.mapper.map(findCat, CategoryDto.class);
	}

	
	
	public List<CategoryDto> getAll() {

		List<Category> findAll = catRepo.findAll();

		List<CategoryDto> collect = findAll.stream().map(cat -> mapper.map(cat, CategoryDto.class))
				.collect(Collectors.toList());
		
		return collect;
	}
}
