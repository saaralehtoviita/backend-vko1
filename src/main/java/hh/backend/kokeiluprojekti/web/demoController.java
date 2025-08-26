package hh.backend.kokeiluprojekti.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
public class demoController {

    @RequestMapping("/main")
    @ResponseBody

    public String showMessage() {
        return "Ensimmäinen Spring Boot sovellukseni!";
    }

    @RequestMapping("/sayHello")
    @ResponseBody

    public String returnGreeting(@RequestParam (name="nimesi", required=false, defaultValue = "Muumi") String etunimi, @RequestParam int age) {
        return "Hei " + etunimi + ", " + age + " vuotta";
    }

    @RequestMapping("/index") 
    @ResponseBody 
    public String showIndex() {
        return "This is the main page";
    }
    
    @RequestMapping("/contact") 
    @ResponseBody 
    public String showContact() {
        return "This is the contact page";
    }

    @RequestMapping("/locationAndName") //esimerkki urlista: http://localhost:8080/locationAndName?location=city&yourName=Saara
    @ResponseBody

    public String returnLocationAndName(@RequestParam String location, @RequestParam(name="yourName") String name) {
        return "Welcome to the " + location + " " + name + "!";
    }
    
}
