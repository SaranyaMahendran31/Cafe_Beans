package Inspireotech.Cafe_Beans.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


import Inspireotech.Cafe_Beans.DTO.Menu_dto;
import Inspireotech.Cafe_Beans.Repository.Menu_repo;




@Controller
public class MenuController {
	@Autowired
    private Menu_repo menurepo;
	 
    @GetMapping("/Addmenu")
    public String showAddmenuPage() {
      return "Addmenu";
    }

    @PostMapping("/Addmenu")
    public String addMenu(@ModelAttribute("Menu_dto") Menu_dto menudto,
    		                   Model model) {
    	try {
    		menurepo.menu(
    				menudto.getName(), 
    				menudto.getPrice(), 
    				menudto.getImage()
    				);
    		model.addAttribute("msg", "Menu added successfully.");
    		return "Addmenu";
    	}catch (Exception e) {
            model.addAttribute("errorMessage", "Insert failed: " + e.getMessage());
        	return"Addmenu";
    	}
}
  
}