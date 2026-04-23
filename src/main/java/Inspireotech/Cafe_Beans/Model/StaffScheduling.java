package Inspireotech.Cafe_Beans.Model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "StaffScheduling")

public class StaffScheduling {
	    @Id
	   
	    private int staff_id;
	    private LocalDate shift_date;
	    private LocalTime shift_start;
	    private LocalTime shift_end;
	    private String role;
		
	    public StaffScheduling(int staff_id, LocalDate shift_date, LocalTime shift_start, LocalTime shift_end,
				String role) {
			super();
			this.staff_id = staff_id;
			this.shift_date = shift_date;
			this.shift_start = shift_start;
			this.shift_end = shift_end;
			this.role = role;
		}

		public StaffScheduling() {
			super();
			// TODO Auto-generated constructor stub
		}

		public int getStaff_id() {
			return staff_id;
		}

		public void setStaff_id(int staff_id) {
			this.staff_id = staff_id;
		}

		public LocalDate getShift_date() {
			return shift_date;
		}

		public void setShift_date(LocalDate shift_date) {
			this.shift_date = shift_date;
		}

		public LocalTime getShift_start() {
			return shift_start;
		}

		public void setShift_start(LocalTime shift_start) {
			this.shift_start = shift_start;
		}

		public LocalTime getShift_end() {
			return shift_end;
		}

		public void setShift_end(LocalTime shift_end) {
			this.shift_end = shift_end;
		}

		public String getRole() {
			return role;
		}

		public void setRole(String role) {
			this.role = role;
		}
	    
	    

}
