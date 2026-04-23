package Inspireotech.Cafe_Beans.Repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import Inspireotech.Cafe_Beans.Model.AddStaffModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class AddStaff_repo {

	@PersistenceContext
    private EntityManager entityManager;
	
	public String addstaff(String name, String email, String role, String phone, String password) {
		 StoredProcedureQuery sp = entityManager
				 .createStoredProcedureQuery("sp_add_staff", AddStaffModel.class);
		        
		    sp.registerStoredProcedureParameter("name", String.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("email", String.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("role", String.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("phone", String.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("password", String.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);
		    
		    sp.setParameter("name", name);
		    sp.setParameter("email",email);
		    sp.setParameter("role",role);
		    sp.setParameter("phone",phone);
		    sp.setParameter("password", password);
		    
		    sp.execute();
            
		       return ( String) sp.getOutputParameterValue("res");

	}
	 
	public List<AddStaffModel> getallstaff(){
		StoredProcedureQuery sp = entityManager
		        .createStoredProcedureQuery("sp_staff_getall", AddStaffModel.class);

		return sp.getResultList();
		     
	}
}
