package com.shahil;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import java.io.Serializable;

@ManagedBean(name = "student")   // ✅ explicitly define name
@SessionScoped                   // ✅ keep data across pages
public class Student{
	
	private String firstName;
	private String lastName;
	
	// no-args constructor
	public Student() {}
	
	// Getter & Setter
	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String submit() {
	    return "confirmation"; // navigates to confirmation.xhtml
	}
}