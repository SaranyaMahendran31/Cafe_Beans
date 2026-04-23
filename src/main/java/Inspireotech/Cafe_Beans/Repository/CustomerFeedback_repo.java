package Inspireotech.Cafe_Beans.Repository;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class CustomerFeedback_repo {
	
	@PersistenceContext
    private EntityManager entityManager;
	

    public String customerfeedback(	String customer_name,String mobile_no, int rating,String feedback_message,String service_type) {

StoredProcedureQuery sp =
        entityManager.createStoredProcedureQuery("sp_customer_feedback_insert");

sp.registerStoredProcedureParameter("customer_name", String.class, ParameterMode.IN);
sp.registerStoredProcedureParameter("mobile_no", String.class, ParameterMode.IN);
sp.registerStoredProcedureParameter("rating", Integer.class, ParameterMode.IN);
sp.registerStoredProcedureParameter("feedback_message", String.class, ParameterMode.IN);
sp.registerStoredProcedureParameter("service_type", String.class, ParameterMode.IN);
sp.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

sp.setParameter("customer_name", customer_name);
sp.setParameter("mobile_no", mobile_no);
sp.setParameter("rating", rating);
sp.setParameter("feedback_message", feedback_message);
sp.setParameter("service_type", service_type);

sp.execute();

return (String) sp.getOutputParameterValue("res");
}
}
