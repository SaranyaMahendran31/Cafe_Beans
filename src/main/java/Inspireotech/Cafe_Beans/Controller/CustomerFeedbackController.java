package Inspireotech.Cafe_Beans.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import Inspireotech.Cafe_Beans.DTO.CustomerFeedback_dto;
import Inspireotech.Cafe_Beans.Repository.CustomerFeedback_repo;

@Controller
public class CustomerFeedbackController {
	  @Autowired
	    private CustomerFeedback_repo customerfeedbackrepo;
	   
	  @GetMapping("/CustomerFeedback")
	  public String showcustomerfeedback() {
		  return"CustomerFeedback";
	  }
	  @PostMapping("/CustomerFeedback")
	    public String SaveCustomerFeedback(
	            @ModelAttribute("CustomerFeedback_dto") CustomerFeedback_dto customerfeedbackdto,
	            Model model) {

	        try {

	            customerfeedbackrepo.customerfeedback(
	                    customerfeedbackdto.getCustomer_name(),
	                    customerfeedbackdto.getMobile_no(),
	                    customerfeedbackdto.getRating(),
	                    customerfeedbackdto.getFeedback_message(),
	                    customerfeedbackdto.getService_type()
	            );

	            model.addAttribute("msg", "Customer Feedback insert successfully.");
	            return "redirect:/CustomerFeedback";

	        } catch (Exception e) {

	            model.addAttribute("errorMessage", "Insert failed: " + e.getMessage());
	            return "CustomerFeedback";
	        }
	    }
	}
	