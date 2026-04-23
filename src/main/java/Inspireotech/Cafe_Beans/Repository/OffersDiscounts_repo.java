package Inspireotech.Cafe_Beans.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import Inspireotech.Cafe_Beans.Model.OffersDiscountsModel;
import Inspireotech.Cafe_Beans.Model.ServiceOrderModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class OffersDiscounts_repo {
   
    @PersistenceContext
    private EntityManager entityManager;
    
    public List<OffersDiscountsModel> getAllOffers() {
    	 StoredProcedureQuery sp = entityManager
                 .createStoredProcedureQuery( "sp_offers_getall", OffersDiscountsModel.class);

         return sp.getResultList(); 
     
    }
    
}
