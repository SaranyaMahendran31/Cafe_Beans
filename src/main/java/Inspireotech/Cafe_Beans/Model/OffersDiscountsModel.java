package Inspireotech.Cafe_Beans.Model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Offers_Discounts")
public class OffersDiscountsModel {
	
	 @Id
	
	 private int offer_id;
     private String offer_name;
     private String offer_type;
     private int discount_value;
	  private LocalDate start_date;
	  private LocalDate end_date;
	  private String applicable_item;
	  private String status;
	  private LocalDateTime createdAt;
	  private LocalDateTime updatedAt;
	
	  public OffersDiscountsModel(int offer_id, String offer_name, String offer_type, int discount_value,
			LocalDate start_date, LocalDate end_date, String applicable_item, String status, LocalDateTime createdAt,
			LocalDateTime updatedAt) {
		super();
		this.offer_id = offer_id;
		this.offer_name = offer_name;
		this.offer_type = offer_type;
		this.discount_value = discount_value;
		this.start_date = start_date;
		this.end_date = end_date;
		this.applicable_item = applicable_item;
		this.status = status;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public OffersDiscountsModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getOffer_id() {
		return offer_id;
	}

	public void setOffer_id(int offer_id) {
		this.offer_id = offer_id;
	}

	public String getOffer_name() {
		return offer_name;
	}

	public void setOffer_name(String offer_name) {
		this.offer_name = offer_name;
	}

	public String getOffer_type() {
		return offer_type;
	}

	public void setOffer_type(String offer_type) {
		this.offer_type = offer_type;
	}

	public int getDiscount_value() {
		return discount_value;
	}

	public void setDiscount_value(int discount_value) {
		this.discount_value = discount_value;
	}

	public LocalDate getStart_date() {
		return start_date;
	}

	public void setStart_date(LocalDate start_date) {
		this.start_date = start_date;
	}

	public LocalDate getEnd_date() {
		return end_date;
	}

	public void setEnd_date(LocalDate end_date) {
		this.end_date = end_date;
	}

	public String getApplicable_item() {
		return applicable_item;
	}

	public void setApplicable_item(String applicable_item) {
		this.applicable_item = applicable_item;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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
	