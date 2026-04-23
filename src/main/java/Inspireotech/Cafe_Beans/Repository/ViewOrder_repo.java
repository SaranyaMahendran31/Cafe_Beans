package Inspireotech.Cafe_Beans.Repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import Inspireotech.Cafe_Beans.Model.ViewOrderModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class ViewOrder_repo {
	
	@PersistenceContext
	 private EntityManager entityManager;
	
	 public String vieworder(String item_name,  int quantity,  double price,  String status) {
		 StoredProcedureQuery sp = entityManager
				 .createStoredProcedureQuery("sp_order_inserts", ViewOrderModel.class);
	      
			    sp.registerStoredProcedureParameter("item_name", String.class, ParameterMode.IN);
			    sp.registerStoredProcedureParameter("quantity", Integer.class, ParameterMode.IN);
			    sp.registerStoredProcedureParameter("price", Double.class, ParameterMode.IN);
			    sp.registerStoredProcedureParameter("status", String.class, ParameterMode.IN);
			    sp.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);
			    
			    sp.setParameter("item_name", item_name);
			    sp.setParameter("quantity",quantity);
			    sp.setParameter("price",price);
			    sp.setParameter("status",status);
			    
			    sp.execute();
			    return ( String) sp.getOutputParameterValue("res");
	 }
	 
		public List<ViewOrderModel> getallorder(){
			StoredProcedureQuery sp = entityManager
			        .createStoredProcedureQuery("sp_order_getall", ViewOrderModel.class);

			//sp.execute();
		    return sp.getResultList();
			
			
		}
		public String deleteallorder(){
			StoredProcedureQuery sp = entityManager
			        .createStoredProcedureQuery("sp_order_delete_all");
			sp.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);
			
			sp.execute();
			return ( String) sp.getOutputParameterValue("res");
			
		}

	

}
