package in.nit.service.ImplL.Rest;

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

import in.nit.Model.Payload.ApiResponse;
import in.nit.Model.Payload.CategoryDto;
import in.nit.service.IMPL.CategoryServiceIMPL;

@RestController
@RequestMapping("/category")
public class CategoryRestController {

	@Autowired
	private CategoryServiceIMPL catService;
	
	
	@PostMapping("/create")
	public ResponseEntity<CategoryDto> create(@RequestBody CategoryDto dto){
		
		CategoryDto create = catService.create(dto);
		return new ResponseEntity<CategoryDto>(create, HttpStatus.CREATED);
	}
	
	
	@PutMapping("/update/{id}")
	public ResponseEntity<CategoryDto> update(@RequestBody CategoryDto dto, @PathVariable int id){
		
		CategoryDto updateCategory = catService.updateCategory(dto, id);
		return new ResponseEntity<CategoryDto>(updateCategory, HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ApiResponse> delete(@PathVariable int id){
		
		catService.deleteCategory(id);
		return new ResponseEntity<ApiResponse>(new ApiResponse("category deleted successfully", true),HttpStatus.OK);
	}
	
	@GetMapping("/getCategory/{id}")
	public ResponseEntity<CategoryDto> getCategoryById(@PathVariable int id){
		
		CategoryDto category = catService.getCategory(id);
		return new ResponseEntity<CategoryDto>(category, HttpStatus.OK);
	}
	
	
	@GetMapping("/all")
	public ResponseEntity<List<CategoryDto>> getAll(){
		
		List<CategoryDto> all = catService.getAll();
		return new ResponseEntity<List<CategoryDto>>(all, HttpStatus.ACCEPTED);
	}
	
	
}
