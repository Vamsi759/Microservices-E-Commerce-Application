package ap.main.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("api")
public class HomeController {

    @GetMapping("/index")
    public String home(Model model) {
    	
    	
        return "index";
    }
    
    @GetMapping("/index2")
    public String home2(Model model) {
    	
    	
        return "index2";
    }
}