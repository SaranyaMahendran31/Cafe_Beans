package Inspireotech.Cafe_Beans.Repository;

import org.springframework.stereotype.Repository;


import Inspireotech.Cafe_Beans.Model.UserModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class User_repo {
	
	@PersistenceContext
    private EntityManager entityManager;
	
	public String login(String name, String password) {
		 StoredProcedureQuery sp = entityManager
			        .createStoredProcedureQuery("sp_User_login", UserModel.class);

			    sp.registerStoredProcedureParameter("name", String.class, ParameterMode.IN);
			    sp.registerStoredProcedureParameter("password", String.class, ParameterMode.IN);
			    sp.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

			    sp.setParameter("name", name);
			    sp.setParameter("password", password);

			    sp.execute();
                    
			       return ( String) sp.getOutputParameterValue("res");

	}
			   
			
	
	public  String signup(String id, String name, String password) {
		try {
	        StoredProcedureQuery sp = entityManager
	        		.createStoredProcedureQuery("sp_Users_insert",UserModel.class)
	        		.registerStoredProcedureParameter("id",  String.class, ParameterMode.IN)
	        		.registerStoredProcedureParameter("name",String.class, ParameterMode.IN)
	        		.registerStoredProcedureParameter("password", String.class, ParameterMode.IN);
	        sp.setParameter("id",id);
	        sp.setParameter("name",name);
	        sp.setParameter("password",password);
	        
	        sp.execute();

	        return ( String) sp.getOutputParameterValue("res");

		}catch (Exception e) {
	        return null;
	}
	}
}
