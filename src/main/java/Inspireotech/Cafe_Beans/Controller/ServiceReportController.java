package Inspireotech.Cafe_Beans.Controller;



import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import Inspireotech.Cafe_Beans.Model.ServiceOrderModel;
import Inspireotech.Cafe_Beans.Repository.serviceReports_repo;

@Controller
public class ServiceReportController {
	
	  @Autowired
	    private serviceReports_repo servicereportsrepo;

	    @GetMapping("/ServiceReports")
	    public String serviceReports(
	            @RequestParam(required = false) String startDate,
	            @RequestParam(required = false) String endDate,
	            Model model) {

	        List<ServiceOrderModel> reports;

	        try {
	            if (startDate != null && endDate != null) {
	                DateTimeFormatter formatter = null;
					LocalDateTime start = LocalDateTime.parse(startDate.trim(), formatter);
	                LocalDateTime end = LocalDateTime.parse(endDate.trim(), formatter);
	                reports = servicereportsrepo.getServiceReports();
	            } else {
	                reports = servicereportsrepo.getServiceReports();
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            reports = servicereportsrepo.getServiceReports(); // fallback to all reports
	        }

	        model.addAttribute("reports", reports);
	        return "ServiceReports";
	    }
	 }
