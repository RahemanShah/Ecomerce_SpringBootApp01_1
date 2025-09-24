package in.nit.Model;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name="CATEGORY_DATA")
public class Category {

	@Id
	private int categoryId;
	private String catTitle;
	
	//@OneToMany(mappedBy = "Category", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OneToMany
	private List<Product>product;
	
	//public List<Product> get
}
