package Inspireotech.Cafe_Beans.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import Inspireotech.Cafe_Beans.DTO.StaffScheduling_dto;
import Inspireotech.Cafe_Beans.Repository.StaffScheduling_repo;

@Controller
public class StaffSchedulingController {
	
	 @Autowired
	    private StaffScheduling_repo staffschedulingrepo;
	 
	 @GetMapping("/StaffScheduling")
	 public String staffSchedulingPage(Model model) {

	     model.addAttribute("StaffScheduling_dto", new StaffScheduling_dto());

	     return "StaffScheduling";
	 }

	 
	   @PostMapping("/StaffScheduling")
	   public String insertStaffScheduling(@ModelAttribute("StaffScheduling_dto")StaffScheduling_dto StaffSchedulingdto,
			   Model model) {
		   try {
			   staffschedulingrepo.insertSchedule(
					   StaffSchedulingdto.getStaff_id(),
					   StaffSchedulingdto.getShift_date(),
					   StaffSchedulingdto.getShift_start(),
					   StaffSchedulingdto.getShift_end(),
					   StaffSchedulingdto.getRole() 
					);
			   model.addAttribute("msg", "Staff Schedule Added Successfully");
               return "redirect:/StaffScheduling";
			   
		   } catch (Exception e) {
	             model.addAttribute("errorMessage", "Insert failed: " + e.getMessage());
	             return "StaffScheduling";
	         }
	   }
}
