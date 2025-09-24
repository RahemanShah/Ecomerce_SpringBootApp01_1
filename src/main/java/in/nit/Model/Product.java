package in.nit.Model;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.ManyToAny;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name= "ECOMPRD")
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)    //the generated value will take primary key to save student data
	private int prodId;
	private String prodName;
	private Boolean prodStock;
	private Double prodPrice;
	private int prodQuantity;
	private Boolean prodLive;
	private String prodImgname;
	private String prodDesc;
	
	@ManyToOne(fetch = FetchType.EAGER)
	private Category category;
	

	

}
