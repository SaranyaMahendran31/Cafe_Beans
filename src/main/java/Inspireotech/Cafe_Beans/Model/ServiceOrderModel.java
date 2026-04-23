package Inspireotech.Cafe_Beans.Model;


import java.time.LocalDateTime;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ServiceOrders")
public class ServiceOrderModel {
      @Id
      private int id;

      private int order_id;
      private LocalDateTime order_date;
      private LocalDateTime completion_time;
      private int staff_id;
      private String status;
      private int service_time_minutes;
      private LocalDateTime created_at;
      private LocalDateTime updated_at;
	
      public ServiceOrderModel(int id, int order_id, LocalDateTime order_date, LocalDateTime completion_time,
			int staff_id, String status, int service_time_minutes, LocalDateTime created_at, LocalDateTime updated_at) {
		super();
		this.id = id;
		this.order_id = order_id;
		this.order_date = order_date;
		this.completion_time = completion_time;
		this.staff_id = staff_id;
		this.status = status;
		this.service_time_minutes = service_time_minutes;
		this.created_at = created_at;
		this.updated_at = updated_at;
	}

	public ServiceOrderModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getOrder_id() {
		return order_id;
	}

	public void setOrder_id(int order_id) {
		this.order_id = order_id;
	}

	public LocalDateTime getOrder_date() {
		return order_date;
	}

	public void setOrder_date(LocalDateTime order_date) {
		this.order_date = order_date;
	}

	public LocalDateTime getCompletion_time() {
		return completion_time;
	}

	public void setCompletion_time(LocalDateTime completion_time) {
		this.completion_time = completion_time;
	}

	public int getStaff_id() {
		return staff_id;
	}

	public void setStaff_id(int staff_id) {
		this.staff_id = staff_id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getService_time_minutes() {
		return service_time_minutes;
	}

	public void setService_time_minutes(int service_time_minutes) {
		this.service_time_minutes = service_time_minutes;
	}

	public LocalDateTime getCreated_at() {
		return created_at;
	}

	public void setCreated_at(LocalDateTime created_at) {
		this.created_at = created_at;
	}

	public LocalDateTime getUpdated_at() {
		return updated_at;
	}

	public void setUpdated_at(LocalDateTime updated_at) {
		this.updated_at = updated_at;
	}

    
	  
	 
}
