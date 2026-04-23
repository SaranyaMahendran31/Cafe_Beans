package Inspireotech.Cafe_Beans.Repository;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class StaffScheduling_repo {
	@PersistenceContext
    private EntityManager entityManager;

    public String insertSchedule(
            int staffId,
            LocalDate shiftDate,
            LocalTime shiftStart,
            LocalTime shiftEnd,
            String role) {

        StoredProcedureQuery sp =
                entityManager.createStoredProcedureQuery("sp_staff_schedule_insert");

        sp.registerStoredProcedureParameter("staff_id", Integer.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("shift_date", LocalDate.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("shift_start", LocalTime.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("shift_end", LocalTime.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("role", String.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("res", String.class, ParameterMode.OUT);

        sp.setParameter("staff_id", staffId);
        sp.setParameter("shift_date", shiftDate);
        sp.setParameter("shift_start", shiftStart);
        sp.setParameter("shift_end", shiftEnd);
        sp.setParameter("role", role);

        sp.execute();

        return (String) sp.getOutputParameterValue("res");
    }
}
