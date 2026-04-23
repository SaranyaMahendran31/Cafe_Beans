package Inspireotech.Cafe_Beans.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Repository;

import Inspireotech.Cafe_Beans.Model.ServiceOrderModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class serviceReports_repo {
    @PersistenceContext
    private EntityManager entityManager;
    public List<ServiceOrderModel> getServiceReports() {

        StoredProcedureQuery sp = entityManager
                .createStoredProcedureQuery( "sp_servicereport_getall", ServiceOrderModel.class);

        return sp.getResultList(); 
    }
	
}
