package Inspireotech.Cafe_Beans.Controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


import Inspireotech.Cafe_Beans.DTO.AddStaff_dto;
import Inspireotech.Cafe_Beans.Model.AddStaffModel;
import Inspireotech.Cafe_Beans.Repository.AddStaff_repo;

@Controller
public class AddStaffController {

    @Autowired
    private AddStaff_repo addstaffrepo;

    @GetMapping("/Addstaff")
    public String showaddstaffPage() {
        return "Addstaff";
    }
    @PostMapping("/saveStaff")
    public String saveStaff(@ModelAttribute("AddStaff_dto") AddStaff_dto addstaffdto,
                            Model model) {
        try {
        	addstaffrepo.addstaff(
        			 addstaffdto.getName(),
                     addstaffdto.getEmail(),
                     addstaffdto.getRole(),
                     addstaffdto.getPhone(),
                     addstaffdto.getPassword()
                     );
        			model.addAttribute("msg", "Inserted successfully.");
                   return "redirect:/Viewstaff";
        } catch (Exception e) {
             model.addAttribute("errorMessage", "Insert failed: " + e.getMessage());
            return "Addstaff";
        }
    }

    @GetMapping("/Viewstaff")
    public String showviewStaffPage(Model model) {
        List<AddStaffModel> staffList = addstaffrepo.getallstaff();
        model.addAttribute("staffList", staffList);
        return "Viewstaff"; 
    }


}
