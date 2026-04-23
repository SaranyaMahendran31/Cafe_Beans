package Inspireotech.Cafe_Beans.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewMenuController {
	@GetMapping("/ViewMenu")
    public String viewMenu() {
        return "ViewMenu";
    }


}
