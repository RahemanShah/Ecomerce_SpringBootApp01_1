package in.nit.Model.Payload;

import java.util.List;

import javax.persistence.OneToMany;

import in.nit.Model.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDto {

	private int categoryId;
	private String catTitle;
	
}
