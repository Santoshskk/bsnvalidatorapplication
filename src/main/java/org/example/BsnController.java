package org.example;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BsnController {

    @GetMapping("/")
    public String form() {
        return "index";
    }

    @PostMapping("/check")
    public String check(@RequestParam String bsn, Model model) {
        String s = bsn == null ? "" : bsn.trim();

        if ("q".equalsIgnoreCase(s)) {
            model.addAttribute("stopped", true);
            return "index";
        }

        boolean ok = BSNValidator.isValid(s);
        model.addAttribute("checked", true);
        model.addAttribute("ok", ok);
        model.addAttribute("bsn", s);
        return "index";
    }
}
