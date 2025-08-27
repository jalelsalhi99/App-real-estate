package Utils;

import org.springframework.http.HttpStatus;

public class HttpResponse {
	
	private String message;
	private HttpStatus status;
	private Object object;

	public HttpResponse(String message, HttpStatus status, Object object) {
		super();
		this.message = message;
		this.status = status;
		this.object = object;
	}

	public HttpResponse(String message, HttpStatus status) {
		super();
		this.message = message;
		this.status = status;
	}

	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public HttpStatus getStatus() {
		return status;
	}
	public void setStatus(HttpStatus status) {
		this.status = status;
	}
	public Object getObject() {return object;}
	public void setObject(Object object) { this.object = object; }
	
	

}
