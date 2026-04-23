package Inspireotech.Cafe_Beans.Model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "CustomerFeedback")
public class CustomerFeedbackModel {
    @Id
	private int feedback_id;

    private String customer_name;
    private String mobile_no;
    private int rating;
    private String feedback_message;
    private String service_type;
    private LocalDateTime created_at;
	
    public CustomerFeedbackModel(int feedback_id, String customer_name, String mobile_no, int rating,
			String feedback_message, String service_type, LocalDateTime created_at) {
		super();
		this.feedback_id = feedback_id;
		this.customer_name = customer_name;
		this.mobile_no = mobile_no;
		this.rating = rating;
		this.feedback_message = feedback_message;
		this.service_type = service_type;
		this.created_at = created_at;
	}

	public CustomerFeedbackModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getFeedback_id() {
		return feedback_id;
	}

	public void setFeedback_id(int feedback_id) {
		this.feedback_id = feedback_id;
	}

	public String getCustomer_name() {
		return customer_name;
	}

	public void setCustomer_name(String customer_name) {
		this.customer_name = customer_name;
	}

	public String getMobile_no() {
		return mobile_no;
	}

	public void setMobile_no(String mobile_no) {
		this.mobile_no = mobile_no;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public String getFeedback_message() {
		return feedback_message;
	}

	public void setFeedback_message(String feedback_message) {
		this.feedback_message = feedback_message;
	}

	public String getService_type() {
		return service_type;
	}

	public void setService_type(String service_type) {
		this.service_type = service_type;
	}

	public LocalDateTime getCreated_at() {
		return created_at;
	}

	public void setCreated_at(LocalDateTime created_at) {
		this.created_at = created_at;
	}
    
    
}
