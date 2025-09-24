package in.nit.service.IMPL;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.nit.Model.Category;
import in.nit.Model.Product;
import in.nit.Model.Payload.CategoryDto;
import in.nit.Model.Payload.ProductDto;
import in.nit.repo.CategoryRepo;
import in.nit.repo.ProductRepository;
import in.nit.service.Rest.Exception.ProducCustome_Exception;

@Service
public class ProductServiceIMPL 
{
	@Autowired
	private ProductRepository prodRepo;
	
	@Autowired
	private CategoryRepo catRepo;
	
	
	public ProductDto createProduct(ProductDto product, int id) {
	
		//fetch category is available or not
		
		Category findCatId = catRepo.findById(id).orElseThrow(() -> new ProducCustome_Exception("This categoryId not There"));
		
		//prodDto to product
		Product prodObj = toEntity(product);
		prodObj.setCategory(findCatId);
		
		Product save = prodRepo.save(prodObj);
		
		//prod to prodDto
		ProductDto dto = toDto(save);
		
		return dto;
	}
	
	
	
	public List<ProductDto> viewAll(){
		//prodDto to prod
		List<Product> findAll = prodRepo.findAll();
		
		//product object to productDto
		//List<ProductDto> collect = findAll.stream().map(product -> toDto(product)).collect(Collectors.toList());
		
		//return collect;
		
		//product object to productDto
		ArrayList<ProductDto> dtoArr = new ArrayList<>();
		
		for(Product prds : findAll) {
			dtoArr.add(toDto(prds));
		}
		return dtoArr;
	}
	
	
	
	public ProductDto viewProductById(int id) {
		
		Product findById = prodRepo.findById(id).orElseThrow(() -> new ProducCustome_Exception(id+": Product Not found Exception"));
		
		ProductDto dto = toDto(findById);
		
		return dto;
		
		
	}
	
	
	public void ProductDelete(Integer id) {
		Product prodDel = prodRepo.findById(id).orElseThrow(() -> new ProducCustome_Exception(id+": Product Not There to delete"));
		prodRepo.delete(prodDel);
	}
	
	
	public ProductDto updateProduct(int id, ProductDto product) {
		
		Product oldProduct = prodRepo.findById(id).orElseThrow(() -> new ProducCustome_Exception(id+": Product Not Found"));
		
		if(oldProduct!=null) {
		
		oldProduct.setProdName(product.getProdName());
		oldProduct.setProdLive(product.getProdLive());
		oldProduct.setProdDesc(product.getProdDesc());
		oldProduct.setProdImgname(product.getProdImgname());
		oldProduct.setProdQuantity(product.getProdQuantity());
		oldProduct.setProdStock(product.getProdStock());
		oldProduct.setProdPrice(product.getProdPrice());
		
		Product save = prodRepo.save(oldProduct);
		
		ProductDto dto = toDto(save);
		
		   return dto;
		}
		return null;
	}
	
	//prodDto ro prod
	public Product toEntity(ProductDto prodDto) {
		
		Product p = new Product();
		
		p.setProdId(prodDto.getProdId());
		p.setProdName(prodDto.getProdName());
		p.setProdDesc(prodDto.getProdDesc());
		p.setProdImgname(prodDto.getProdImgname());
		p.setProdLive(prodDto.getProdLive());
		p.setProdPrice(prodDto.getProdPrice());
		p.setProdQuantity(prodDto.getProdQuantity());
		p.setProdStock(prodDto.getProdStock());
		
		return p;
	}
	
	
	//prod to prodDto
	public ProductDto toDto(Product product) {
		
		ProductDto dto = new ProductDto();
		
		dto.setProdId(product.getProdId());
		dto.setProdName(product.getProdName());
		dto.setProdDesc(product.getProdDesc());
		dto.setProdImgname(product.getProdImgname());
		dto.setProdLive(product.getProdLive());
		dto.setProdPrice(product.getProdPrice());
		dto.setProdStock(product.getProdStock());
		dto.setProdQuantity(product.getProdQuantity());
		
		CategoryDto catDto = new CategoryDto();
		catDto.setCategoryId(product.getCategory().getCategoryId());
		catDto.setCatTitle(product.getCategory().getCatTitle());
		
		dto.setCategoryDto(catDto);
		
		return dto;
	}
}
