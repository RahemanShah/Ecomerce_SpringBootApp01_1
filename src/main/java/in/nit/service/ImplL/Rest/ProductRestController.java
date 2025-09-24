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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import in.nit.Model.Product;
import in.nit.Model.Payload.ProductDto;
import in.nit.service.IMPL.ProductServiceIMPL;

@RestController
@RequestMapping("/prod")
public class ProductRestController 
{
	@Autowired
	private ProductServiceIMPL prodService;
	
	@PostMapping("/create/{id}")
	@ResponseBody
	public  ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto product, @PathVariable int id) {
		
		ProductDto createProduct = prodService.createProduct(product, id);
		return new ResponseEntity<ProductDto>(createProduct, HttpStatus.CREATED);
	}
	
	
	@GetMapping("/viewAll")
	public ResponseEntity<List<ProductDto>> viewAll(){
		
		List<ProductDto> viewAll = prodService.viewAll();
		return new ResponseEntity<List<ProductDto>>(viewAll, HttpStatus.ACCEPTED);
	}
	
	
	@GetMapping("/view/{id}")
	public ResponseEntity<ProductDto> viewProductById(@PathVariable Integer id) {
		
		ProductDto viewProductById = prodService.viewProductById(id);
		return new ResponseEntity<ProductDto>(viewProductById, HttpStatus.ACCEPTED);
	}
	
	
	@DeleteMapping("/del/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable Integer id) {
		
		prodService.ProductDelete(id);
		String Message = "Id Deleted "+id+"Successfully";
		return new ResponseEntity<String>(Message, HttpStatus.OK);
	}
	
	
	@PutMapping("/update/{id}")
	public ResponseEntity<ProductDto> updteProduct(@RequestBody ProductDto product ,@PathVariable int id) {
		
		ProductDto updateProduct = prodService.updateProduct(id, product);
		return new ResponseEntity<ProductDto>(updateProduct, HttpStatus.ACCEPTED);
	}
	
}
