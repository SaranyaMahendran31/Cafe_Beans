package Inspireotech.Cafe_Beans.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


import Inspireotech.Cafe_Beans.DTO.TableReservation_dto;
import Inspireotech.Cafe_Beans.Repository.TableReservation_repo;


@Controller
public class TableReservationController {
	
	
	  @Autowired
	  private TableReservation_repo tableReservationrepo;
	 
	  @GetMapping("/TableReservation")
	  public String TableReservationPage(Model model) {

		  model.addAttribute("TableReservation_dto", new TableReservation_dto());
          return "TableReservation"; 
	  }

	  @PostMapping("/TableReservation")
	  public String addTable(@ModelAttribute("TableReservation_dto") TableReservation_dto tablereservationdto,
              Model model) {
			try {
				tableReservationrepo.saveReservation(
						tablereservationdto.getCustomer_name(),
						tablereservationdto.getMobile_no(),
						tablereservationdto.getTable_no(),
						tablereservationdto.getPersons_count(),
						tablereservationdto.getReservation_date(),
						tablereservationdto.getReservation_time()
						
						);
				model.addAttribute("msg", "Table Reserved Successfully ✅");
                return "redirect:TableReservation";
						
						
				
			}catch (Exception e) {
				  
				model.addAttribute("errorMessage", "Insert failed: " + e.getMessage());
		        	return"redirect:TableReservation";
				
				
			}
	  }



}