package com.api.models.request;

public class ProfileUpdateRequest {

	private String firstName;
	private String lastName;
	private String mobileNumber;
	private String email;
	
	public ProfileUpdateRequest() {
		
	}

	public ProfileUpdateRequest(String firstName, String lastName, String mobileNumber, String email) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.mobileNumber = mobileNumber;
		this.email = email;
	}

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

	public String getmobileNumber() {
		return mobileNumber;
	}

	public void setmobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "ProfileUpdateRequest [firstName=" + firstName + ", lastName=" + lastName + ", mobileNumber="
				+ mobileNumber + ", email=" + email + "]";
	}
	
	public static class Builder{
		private String firstName;
		private String lastName;
		private String mobileNumber;
		private String email;
		
		public Builder firstName(String firstName) {
			this.firstName=firstName;
			return this;
		}
		public Builder lastName(String lastName) {
			this.lastName=lastName;
			return this;
		}
		public Builder mobileNumber(String mobileNumber) {
			this.mobileNumber=mobileNumber;
			return this;
		}
		public Builder email(String email) {
			this.email=email;
			return this;
		}
		
		public ProfileUpdateRequest build() {
			ProfileUpdateRequest profileUpdateRequest=new ProfileUpdateRequest(firstName, lastName, mobileNumber, email);
			return profileUpdateRequest;
		}
		
	}
}
