package Inspireotech.Cafe_Beans.DTO;

import java.time.LocalDateTime;

public class Invoice_dto {
	    private int id;
	    private int bill_id;
	    private String itemName;
	    private int quantity;
	    private double price; 
	    private double totalprice;
	    private LocalDateTime createdAt;
		public Invoice_dto(int id, int bill_id, String itemName, int quantity, double price, double totalprice,
				LocalDateTime createdAt) {
			super();
			this.id = id;
			this.bill_id = bill_id;
			this.itemName = itemName;
			this.quantity = quantity;
			this.price = price;
			this.totalprice = totalprice;
			this.createdAt = createdAt;
		}
		public Invoice_dto() {
			super();
			// TODO Auto-generated constructor stub
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public int getBill_id() {
			return bill_id;
		}
		public void setBill_id(int bill_id) {
			this.bill_id = bill_id;
		}
		public String getItemName() {
			return itemName;
		}
		public void setItemName(String itemName) {
			this.itemName = itemName;
		}
		public int getQuantity() {
			return quantity;
		}
		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}
		public double getPrice() {
			return price;
		}
		public void setPrice(double price) {
			this.price = price;
		}
		public double getTotalprice() {
			return totalprice;
		}
		public void setTotalprice(double totalprice) {
			this.totalprice = totalprice;
		}
		public LocalDateTime getCreatedAt() {
			return createdAt;
		}
		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}
	    
	    
		
}