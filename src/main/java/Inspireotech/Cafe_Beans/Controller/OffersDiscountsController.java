package Inspireotech.Cafe_Beans.Controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import Inspireotech.Cafe_Beans.Model.OffersDiscountsModel;
import Inspireotech.Cafe_Beans.Repository.OffersDiscounts_repo;



@Controller
public class OffersDiscountsController {
	 @Autowired
	    private OffersDiscounts_repo OffersDiscountsrepo;
	   
	 @GetMapping("/OffersDiscounts")
	    public String showOffers(Model model) {

	      
	        List<OffersDiscountsModel> list =
	        		OffersDiscountsrepo.getAllOffers();
	    model.addAttribute("offersdiscountList", list);
	    return "OffersDiscounts";

}
}