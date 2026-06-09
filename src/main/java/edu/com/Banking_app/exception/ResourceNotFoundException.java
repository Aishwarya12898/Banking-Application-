package edu.com.Banking_app.exception;

public class ResourceNotFoundException extends RuntimeException{
	
	String resourcename;
	String fieldname;
	long fieldid;
	public ResourceNotFoundException(String resourcename, String fieldname, long id) {
		super();
		this.resourcename = resourcename;
		fieldname = fieldname;
		this.fieldid = id;
	}
	
	@Override
	
	public String getMessage() {
		return resourcename + "not found for" + fieldname + "="+ fieldid;
	}

}
