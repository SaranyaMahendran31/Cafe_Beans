package Inspireotech.Cafe_Beans.Repository;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;


@Repository
public class TableReservation_repo {
	
	   @PersistenceContext
	    private EntityManager entityManager;
	   
	   public String saveReservation(
	            String customer_name,
	            String mobile_no,
	            int table_no,
	            int persons_count,
	            LocalDate reservation_date,
	            LocalTime reservation_time)  {
	   
	   StoredProcedureQuery sp =
			   entityManager.createStoredProcedureQuery("sp_table_reserve");

		    sp.registerStoredProcedureParameter("customer_name", String.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("mobile_no", String.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("table_no", Integer.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("persons_count", Integer.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("reservation_date", LocalDate.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("reservation_time", LocalTime.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

		    sp.setParameter("customer_name", customer_name);
	        sp.setParameter("mobile_no", mobile_no);
	        sp.setParameter("table_no", table_no);
	        sp.setParameter("persons_count", persons_count);
	        sp.setParameter("reservation_date", reservation_date);
	        sp.setParameter("reservation_time", reservation_time);

		    sp.execute();

		    return (String) sp.getOutputParameterValue("res");
	   
	   }   

}
