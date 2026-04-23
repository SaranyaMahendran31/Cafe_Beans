package Inspireotech.Cafe_Beans.Model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="TableReservation")
public class TableReservationModel {
    @Id
    private int reservation_id;

    private String customer_name;
    private String mobile_no;
    private int table_no;
    private int persons_count;
    private LocalDate reservation_date;
    private LocalTime reservation_time;
    private String status;
    private LocalDateTime created_at;
	
    public TableReservationModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TableReservationModel(int reservation_id, String customer_name, String mobile_no, int table_no,
			int persons_count, LocalDate reservation_date, LocalTime reservation_time, String status,
			LocalDateTime created_at) {
		super();
		this.reservation_id = reservation_id;
		this.customer_name = customer_name;
		this.mobile_no = mobile_no;
		this.table_no = table_no;
		this.persons_count = persons_count;
		this.reservation_date = reservation_date;
		this.reservation_time = reservation_time;
		this.status = status;
		this.created_at = created_at;
	}

	public int getReservation_id() {
		return reservation_id;
	}

	public void setReservation_id(int reservation_id) {
		this.reservation_id = reservation_id;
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

	public int getTable_no() {
		return table_no;
	}

	public void setTable_no(int table_no) {
		this.table_no = table_no;
	}

	public int getPersons_count() {
		return persons_count;
	}

	public void setPersons_count(int persons_count) {
		this.persons_count = persons_count;
	}

	public LocalDate getReservation_date() {
		return reservation_date;
	}

	public void setReservation_date(LocalDate reservation_date) {
		this.reservation_date = reservation_date;
	}

	public LocalTime getReservation_time() {
		return reservation_time;
	}

	public void setReservation_time(LocalTime reservation_time) {
		this.reservation_time = reservation_time;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getCreated_at() {
		return created_at;
	}

	public void setCreated_at(LocalDateTime created_at) {
		this.created_at = created_at;
	}
    

    
}
