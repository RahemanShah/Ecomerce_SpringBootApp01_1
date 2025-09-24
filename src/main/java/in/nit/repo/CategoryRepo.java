package in.nit.repo;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import in.nit.Model.Category;

public interface CategoryRepo extends JpaRepository<Category, Serializable> {

}
