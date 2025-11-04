
package seu.edu.bd.portfoliojdbc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import seu.edu.bd.portfoliojdbc.model.Project;
import seu.edu.bd.portfoliojdbc.model.ProvidedService;
import seu.edu.bd.portfoliojdbc.service.ProjectService;
import seu.edu.bd.portfoliojdbc.service.ProvideServiceService;

@Controller
public class WebController {

    private final ProjectService projectService;
    private final ProvideServiceService provideServiceService;
    public WebController(ProjectService projectService, ProvideServiceService provideServiceService) {
        this.projectService = projectService;
        this.provideServiceService = provideServiceService;
    }



    @GetMapping("/")
    public String indexPage(Model model) {
        model.addAttribute("project", new Project());
        model.addAttribute("service", new ProvidedService());
        return "index";
    }




    // Mapping for contact form submission
    @GetMapping("/contact")
    public String contactForm(
            @RequestParam(name = "name", required = false) String name,
            @RequestParam(name = "email", required = false) String email,
            @RequestParam(name = "mobile", required = false) String mobile,
            @RequestParam(name = "subject", required = false) String subject,
            @RequestParam(name = "message", required = false) String message,
            @RequestParam(name = "captcha", required = false) String captcha,
            Model model) {

        // Validation: Ensure all fields including CAPTCHA are filled
        if (name == null || name.isEmpty() ||
                (email == null || email.isEmpty()) && (mobile == null || mobile.isEmpty()) ||
                subject == null || subject.isEmpty() ||
                message == null || message.isEmpty() ||
                captcha == null || captcha.isEmpty()) {

            model.addAttribute("error", "All fields, including CAPTCHA, are required.");
            return "index";
        }

        // CAPTCHA validation
        if (!captcha.equals("5")) {
            model.addAttribute("error", "Incorrect CAPTCHA. Please try again.");
            return "index";
        }

        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);

        // Show success message
        model.addAttribute("success", "Thank you! Your message has been sent successfully.");
        return "success";
    } 

    
    @PostMapping("/saveProjectDetails")
    public String submitProject(@ModelAttribute Project p) {
        System.out.println(p.getProjectName()+ " " +p.getProjectDescription()+ " " +p.getProjectTechnologies()+ " " +p.getProjectLink());
        projectService.create(p);
        return "redirect:/"; // Redirect to prevent form resubmission
    }

    @PostMapping("/saveServices")
    public String submitService(@ModelAttribute ProvidedService ps) {
        System.out.println(ps.getServiceName()+ " " +ps.getServiceDescription());
        provideServiceService.create(ps);
        return "redirect:/"; // Redirect to prevent form resubmission
    }

}


