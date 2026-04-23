package Inspireotech.Cafe_Beans.Controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StaffDashboardController {

    @GetMapping("/StaffDashboard")
    public String showstaffdashboard() {
    	  return "StaffDashboard";
    }
}
