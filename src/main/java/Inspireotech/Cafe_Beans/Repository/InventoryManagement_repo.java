package Inspireotech.Cafe_Beans.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Repository;


import Inspireotech.Cafe_Beans.Model.InventoryManagementModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class InventoryManagement_repo {
	
	@PersistenceContext
    private EntityManager entityManager;
	
	public String insertManagementModel(String item_name, String category, int quantity, Double unit_price,
		 String supplier, String image_url, LocalDateTime created_at,
			LocalDateTime updated_at) {
		 StoredProcedureQuery sp = entityManager
				 .createStoredProcedureQuery("sp_inventorymanagement_insert", Inspireotech.Cafe_Beans.Model.InventoryManagementModel.class);
		   
		    sp.registerStoredProcedureParameter("item_name", String.class, ParameterMode.IN);
	        sp.registerStoredProcedureParameter("category", String.class, ParameterMode.IN);
	        sp.registerStoredProcedureParameter("quantity", Integer.class, ParameterMode.IN);
	        sp.registerStoredProcedureParameter("unit_price", Double.class, ParameterMode.IN);
	        sp.registerStoredProcedureParameter("supplier", String.class, ParameterMode.IN);
	        sp.registerStoredProcedureParameter("image_url", String.class, ParameterMode.IN);
	        sp.registerStoredProcedureParameter("created_at", LocalDateTime.class, ParameterMode.IN);
	        sp.registerStoredProcedureParameter("updated_at", LocalDateTime.class, ParameterMode.IN);
	        sp.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);
            
	        
	        sp.setParameter("item_name", item_name);
	        sp.setParameter("category", category);
	        sp.setParameter("quantity", quantity);
	        sp.setParameter("unit_price", unit_price);
	        sp.setParameter("supplier", supplier);
	        sp.setParameter("image_url", image_url);
	        sp.setParameter("created_at", created_at);
	        sp.setParameter("updated_at", updated_at);
	        
	        sp.execute();
	        
	        return (String) sp.getOutputParameterValue("res");

	}
	
	public String updateInventory(int id, String item_name, String category, int quantity, Double unit_price,
            String supplier, String image_url, LocalDateTime updated_at) {
StoredProcedureQuery sp = entityManager
.createStoredProcedureQuery("sp_inventorymanagement_update", InventoryManagementModel.class);

sp.registerStoredProcedureParameter("id", Integer.class, ParameterMode.IN);
sp.registerStoredProcedureParameter("item_name", String.class, ParameterMode.IN);
sp.registerStoredProcedureParameter("category", String.class, ParameterMode.IN);
sp.registerStoredProcedureParameter("quantity", Integer.class, ParameterMode.IN);
sp.registerStoredProcedureParameter("unit_price", Double.class, ParameterMode.IN);
sp.registerStoredProcedureParameter("supplier", String.class, ParameterMode.IN);
sp.registerStoredProcedureParameter("image_url", String.class, ParameterMode.IN);
sp.registerStoredProcedureParameter("updated_at", LocalDateTime.class, ParameterMode.IN);
sp.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

sp.setParameter("id", id);
sp.setParameter("item_name", item_name);
sp.setParameter("category", category);
sp.setParameter("quantity", quantity);
sp.setParameter("unit_price", unit_price);
sp.setParameter("supplier", supplier);
sp.setParameter("image_url", image_url);
sp.setParameter("updated_at", updated_at);

sp.execute();

return (String) sp.getOutputParameterValue("res");
}

	
	public  InventoryManagementModel getInventoryById(int id) {
        StoredProcedureQuery sp = entityManager
                .createStoredProcedureQuery("sp_inventorymanagement_getbyid", InventoryManagementModel.class);
        sp.registerStoredProcedureParameter("id", Integer.class, ParameterMode.IN);
        sp.setParameter("id", id);
        return (InventoryManagementModel) sp.getSingleResult();
	}
	
	public List<InventoryManagementModel > getallinventorymanagement(){
		 StoredProcedureQuery sp = entityManager
				 .createStoredProcedureQuery("sp_inventorymanagement_getall", InventoryManagementModel.class);
		
	        return  sp.getResultList();
		
	}
	
	public  InventoryManagementModel deleteInventoryById(int id) {
        StoredProcedureQuery sp = entityManager
                .createStoredProcedureQuery("sp_inventorymanagement_delete_all", InventoryManagementModel.class);
        sp.registerStoredProcedureParameter("id", Integer.class, ParameterMode.IN);
        sp.setParameter("id", id);
        return (InventoryManagementModel) sp.getSingleResult();
	}

	

}
