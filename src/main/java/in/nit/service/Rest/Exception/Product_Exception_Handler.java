package in.nit.service.Rest.Exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class Product_Exception_Handler {

	@ExceptionHandler(ProducCustome_Exception.class)
	public String HandlerProductNotFoundException(ProducCustome_Exception exp) {
		
		return exp.getMessage();
	}
}
