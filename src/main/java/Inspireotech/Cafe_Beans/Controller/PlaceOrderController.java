package Inspireotech.Cafe_Beans.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


import Inspireotech.Cafe_Beans.DTO.PlaceOrder_dto;
import Inspireotech.Cafe_Beans.Repository.Menu_repo;
import Inspireotech.Cafe_Beans.Repository.PlaceOrder_repo;

@Controller
public class PlaceOrderController {
	 @Autowired
     private PlaceOrder_repo placeorderrepo;
	 
	 @Autowired
	    private Menu_repo menuRepo;
	

	   @GetMapping("/PlaceOrder")
	    public String showplaceorder(Model model) {

	        model.addAttribute("placeOrderDto", new PlaceOrder_dto());
	        
	        model.addAttribute("menuList", menuRepo.getAllMenu());

	        
	        return "PlaceOrder";
	    }

	    @PostMapping("/PlaceOrder")
	    public String placeorder(
	    		@ModelAttribute("placeOrderDto") PlaceOrder_dto placeorderdto,
	            Model model){
	    	   try {
	    		   placeorderdto.setStatus("PENDING");
	    		   
	    		   placeorderrepo.placeorder(
	    				   placeorderdto.getItemName(),
	    				   placeorderdto.getQuantity(),
	    				   placeorderdto.getPrice(),
	    				   placeorderdto.getStatus()
	    				  );
	    		   model.addAttribute("successMessage", "Order placed successfully!");
	                   return "redirect:/ViewOrders";
	    		   
	    	   }catch (Exception e) {
	               model.addAttribute("errorMessage", "Insert failed: " + e.getMessage());
	               return "PlaceOrder";
	    	   }
	    
	    	
	    }
}
