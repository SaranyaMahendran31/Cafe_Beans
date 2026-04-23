package Inspireotech.Cafe_Beans.Repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import Inspireotech.Cafe_Beans.Model.MenuModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class Menu_repo {
	
	@PersistenceContext
    private EntityManager entityManager;
	
	public String menu(String name, Double price, String image) {
		 StoredProcedureQuery sp = entityManager
				 .createStoredProcedureQuery("sp_menu_insert", MenuModel.class);
		    sp.registerStoredProcedureParameter("name", String.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("price", Double.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("image", String.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);
		    
		    sp.setParameter("name", name);
		    sp.setParameter("price",price);
		    sp.setParameter("image",image);
		    
		    sp.execute();
		    
		    return ( String) sp.getOutputParameterValue("res");
		    
	}
	public List<MenuModel>getAllMenu() {
		return entityManager
	            .createQuery("SELECT m FROM MenuModel m"
	            		, MenuModel.class)
	            .getResultList();
	
	}

}
