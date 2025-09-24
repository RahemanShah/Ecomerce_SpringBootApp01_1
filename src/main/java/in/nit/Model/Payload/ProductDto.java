package in.nit.Model.Payload;

import javax.persistence.FetchType;
import javax.persistence.ManyToOne;

import in.nit.Model.Category;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {

	private int prodId;
	private String prodName;
	private Boolean prodStock;
	private Double prodPrice;
	private int prodQuantity;
	private Boolean prodLive;
	private String prodImgname;
	private String prodDesc;
	
	private CategoryDto categoryDto;
	
}
