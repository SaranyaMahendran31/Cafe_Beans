package Inspireotech.Cafe_Beans.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import Inspireotech.Cafe_Beans.DTO.Invoice_dto;
import Inspireotech.Cafe_Beans.Model.InvoiceModel;
import Inspireotech.Cafe_Beans.Repository.Invoice_repo;

@Controller
public class InvoiceController {

    @Autowired
    private Invoice_repo invoicerepo;
    
    @GetMapping("/GenerateInvoice")
    public String showinvoicepage(Model model){
    	   //invoicerepo.moveOrdersToInvoice(); 
        List<InvoiceModel> orders = invoicerepo.getallinvoice();

        double grandTotal = orders.stream()
                .mapToDouble(o -> o.getQuantity() * o.getPrice())
                .sum();

        model.addAttribute("invoiceList", orders);
        model.addAttribute("grandTotal", grandTotal);

        return "GenerateInvoice";
    }
    @PostMapping("/saveInvoice")
    public String saveInvoice(
            @ModelAttribute("Invoice_dto") Invoice_dto invoicedto,
            Model model) {

    	try {
    		invoicerepo.invoice(
    				invoicedto.getBill_id(),
    				invoicedto.getItemName(),
    				invoicedto.getQuantity(),
    				invoicedto.getPrice()
    				);
    		model.addAttribute("msg", "Invoice added successfully");
    		return "GenerateInvoice";
    	}catch(Exception e) {
    		  model.addAttribute("errorMessage", "Insert failed: " + e.getMessage());
              return "redirect:/GenerateInvoice";
    		
    	}
    }
    	 @GetMapping("/viewinvoice")
    	 public String showviewInvoice(Model model) {
    		  List<InvoiceModel> invoiceList = invoicerepo.getallinvoice();
    		  model.addAttribute(" invoiceList",  invoiceList);
    		  return  "redirect:/viewinvoice";
    	 }
    	
    
}
