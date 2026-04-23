package Inspireotech.Cafe_Beans.DTO;

import java.time.LocalDateTime;

public class ServiceOrder_dto {
	private int id;
	  private LocalDateTime orderDate;
	  private LocalDateTime completionTime;
	  private int staffId;
	  private String status;
	  private int serviceTimeMinutes;
	  private LocalDateTime createdAt;
	  private LocalDateTime updatedAt;
	
	  public ServiceOrder_dto(int id, LocalDateTime orderDate, LocalDateTime completionTime, int staffId, String status,
			int serviceTimeMinutes, LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.orderDate = orderDate;
		this.completionTime = completionTime;
		this.staffId = staffId;
		this.status = status;
		this.serviceTimeMinutes = serviceTimeMinutes;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public ServiceOrder_dto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}

	public LocalDateTime getCompletionTime() {
		return completionTime;
	}

	public void setCompletionTime(LocalDateTime completionTime) {
		this.completionTime = completionTime;
	}

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getServiceTimeMinutes() {
		return serviceTimeMinutes;
	}

	public void setServiceTimeMinutes(int serviceTimeMinutes) {
		this.serviceTimeMinutes = serviceTimeMinutes;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	  
	  

}
