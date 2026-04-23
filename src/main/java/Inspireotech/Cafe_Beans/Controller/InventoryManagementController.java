package Inspireotech.Cafe_Beans.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import Inspireotech.Cafe_Beans.DTO.InventoryManagement_dto;
import Inspireotech.Cafe_Beans.Model.InventoryManagementModel;
import Inspireotech.Cafe_Beans.Repository.InventoryManagement_repo;

@Controller
public class InventoryManagementController {

    @Autowired
    private InventoryManagement_repo inventorymanagementrepo;

    @GetMapping("/InventoryManagement")
    public String Inventorymanagement(Model model) {
        List<InventoryManagementModel> inventorymanagementList = inventorymanagementrepo.getallinventorymanagement();
       model.addAttribute("inventorymanagementList", inventorymanagementList);
       model.addAttribute("inventory", new InventoryManagementModel());
       
      
        return "InventoryManagement";
    }

    
    @PostMapping("/insertInventoryManagement")
    public String insertInventoryManagement(@ModelAttribute("inventoryManagement_dto") InventoryManagement_dto inventorydto,
                                          Model model) {
        try {
            inventorymanagementrepo.insertManagementModel(
            		  inventorydto.getItemName(),
            		  inventorydto.getCategory(),
            		  inventorydto.getQuantity(),
            		  inventorydto.getUnitPrice(),
            		  inventorydto.getSupplier(),
            		  inventorydto.getImageUrl(),
            		  LocalDateTime.now(),
                      LocalDateTime.now()
            		
            );

            return "redirect:/InventoryManagement";

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("errorMessage", "Insert failed: " + e.getMessage());
            return "InventoryManagement";
        }
    }


    
    @GetMapping("/EditInventoryManagement")
    public String EditInventorymanagement(@RequestParam("id") int id, Model model) {
        try {
            InventoryManagementModel inv = inventorymanagementrepo.getInventoryById(id);
            model.addAttribute("inv", inv);

            List<InventoryManagementModel> inventorymanagementList = inventorymanagementrepo.getallinventorymanagement();
            model.addAttribute("inventorymanagementList", inventorymanagementList);
            
            return "EditInventoryManagement";


        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("errorMessage", "Failed to load item: " + e.getMessage());
            return "InventoryManagement";
        }
    }
   

  
    @PostMapping("/updateInventoryManagement")
    public String updateInventoryManagement( @ModelAttribute("inventoryManagement_dto") InventoryManagement_dto inventorydto, Model model) { 
    	try { 
    		inventorymanagementrepo.updateInventory(
    				inventorydto.getId(),
    	            inventorydto.getItemName(),
    	            inventorydto.getCategory(),
    	            inventorydto.getQuantity(),
    	            inventorydto.getUnitPrice(),
    	            inventorydto.getSupplier(),
    	            inventorydto.getImageUrl(),
    	            LocalDateTime.now()
    			
    				); 
    		return "redirect:/InventoryManagement"; 
    		} catch (Exception e) {
    			e.printStackTrace(); 
    			model.addAttribute("errorMessage", "Update failed: " + e.getMessage()); 
    			return "InventoryManagement"; 
    			}
    }

   
    @GetMapping("/deleteInventoryManagement")
    public String deleteInventoryManagement(@RequestParam("id") int id, Model model) {
    	try { 
    		inventorymanagementrepo.deleteInventoryById(id); return "redirect:/InventoryManagement"; 
    		} catch (Exception e) {
    			e.printStackTrace();
    			model.addAttribute("errorMessage", "Delete failed: " + e.getMessage());
    	        return "InventoryManagement"; 
    	}
    }
       
}
