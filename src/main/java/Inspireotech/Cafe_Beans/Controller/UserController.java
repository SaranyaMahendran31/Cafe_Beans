package Inspireotech.Cafe_Beans.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


import Inspireotech.Cafe_Beans.DTO.User_dto;


import Inspireotech.Cafe_Beans.Repository.User_repo;
import jakarta.servlet.http.HttpSession;


@Controller
public class UserController {
    @Autowired
    private User_repo userRepository;
    
    @GetMapping("/Home")
    public String showWelcomePage() {
      return "Home";
    }

	@GetMapping("/Admin")
		public String showAdminLoginPage() {
			 return "Admin";
		}

	@GetMapping("/Login")
	public String showLoginPage(Model model) {
	    model.addAttribute("User_dto", new User_dto(null, null, null));
	    return "Login"; 
	}


	  @PostMapping("/Login")
	    public String login(@ModelAttribute("User_dto") User_dto userdto,
	                        Model model,
	                        HttpSession session) {

		    String res = userRepository.login(userdto.getName(), userdto.getPassword());

		    

	        if ("SUCCESS".equals(res)) {
	            session.setAttribute("username", userdto.getName());
	            return "redirect:/Admin";
	        } else {
	            model.addAttribute("err", "Invalid Username or Password");
	            return "Login";
	        }
	        
	}

	@GetMapping("/Signup")
	public String showSignupPage() {
	    return "Signup";
	}

	@PostMapping("/Signup")
	public String signup(@ModelAttribute("User_dto") User_dto userdto,
            Model model,
            HttpSession session) {
{
	    try {
	    	   userRepository.signup(   
	    			  userdto.getId(),   
	    			  userdto.getName(),
		              userdto.getPassword()
		              );
	        model.addAttribute("msg", "Signup successful. Please login.");
	        return "Login";
	    } catch (Exception e) {
	        model.addAttribute("err", "Signup failed. Please try again.");
	        return "Signup";
	    }
}
	
	}
}

