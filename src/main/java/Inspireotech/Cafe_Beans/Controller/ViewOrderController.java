package Inspireotech.Cafe_Beans.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


import Inspireotech.Cafe_Beans.DTO.ViewOrder_dto;
import Inspireotech.Cafe_Beans.Model.ViewOrderModel;
import Inspireotech.Cafe_Beans.Repository.ViewOrder_repo;




@Controller
public class ViewOrderController {
	@Autowired
    private ViewOrder_repo vieworderrepo;
	
	 @GetMapping("/Vieworders")
	    public String showViewOrdersPage(Model model) {
	        List<ViewOrderModel> orders = vieworderrepo.getallorder();

	        double grandTotal = 0.0;
	        for (ViewOrderModel order : orders) {
	            grandTotal += order.getQuantity() * order.getPrice();
	        }

	        model.addAttribute("orders", orders);
	        model.addAttribute("grandTotal", grandTotal);
	        return "Vieworders";
	    }
	    @PostMapping("/Vieworders")
	    public String placeOrder(@ModelAttribute("ViewOrder_dto") ViewOrder_dto vieworderdto,
	                             Model model) {
		 try {
			 vieworderrepo.vieworder(
					    vieworderdto.getItemName(),
					    vieworderdto.getQuantity(),
					    vieworderdto.getPrice(),
					    vieworderdto.getStatus()
					);
           model.addAttribute("msg", "Inserted successfully.");
	        return "redirect:/Vieworders";
		 
		 }catch (Exception e) {
        model.addAttribute("errorMessage", "Insert failed: " + e.getMessage());
       return "Vieworders";
    
	}
}
	
	@PostMapping("/orders_clear")
	public String clearAllOrders() {
	    vieworderrepo.deleteallorder();
	    return "redirect:/Vieworders";
	}

	
	
	
}