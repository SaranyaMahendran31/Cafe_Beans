package Inspireotech.Cafe_Beans.Repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import Inspireotech.Cafe_Beans.Model.InvoiceModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class Invoice_repo {
	
	@PersistenceContext
    private EntityManager entityManager;
	
	public String invoice(Integer bill_id, String item_name, Integer quantity, Double price) {
		
		 StoredProcedureQuery sp = entityManager
				 .createStoredProcedureQuery("sp_invoice_insert", InvoiceModel.class);
		    sp.registerStoredProcedureParameter("bill_id", String.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("item_name", String.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("quantity", Integer.class, ParameterMode.IN);
		    sp.registerStoredProcedureParameter("price", Double.class, ParameterMode.IN);

		    sp.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);
		    
		    sp.setParameter("bill_id", item_name);
		    sp.setParameter("item_name", item_name);
		    sp.setParameter("quantity",quantity);
		    sp.setParameter("price",price);
		    
		    
		    sp.execute();
            
		       return ( String) sp.getOutputParameterValue("res");

	
	}
	public List<InvoiceModel> getallinvoice(){
		StoredProcedureQuery sp = entityManager
		        .createStoredProcedureQuery("sp_invoice_getall",  InvoiceModel.class);

		  return sp.getResultList();
	}
	public List<InvoiceModel> getbybillinvoice(){
		StoredProcedureQuery sp = entityManager
		        .createStoredProcedureQuery("sp_invoice_get_by_bill",  InvoiceModel.class);

		  return sp.getResultList();
	}
	
	public void moveOrdersToInvoice() {
	    StoredProcedureQuery sp = entityManager
	        .createStoredProcedureQuery("sp_move_orders_to_invoice");

	    sp.execute(); 
	  
	}
	public void clearInvoice() {
	    entityManager
	      .createStoredProcedureQuery("sp_clear_invoice")
	      .execute();
	}

}
