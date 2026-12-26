package com.petsitting;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FrontendRoutes {
    @GetMapping({"/login", "/register", "/workspace", "/pets", "/addresses", "/book", "/agent", "/sitter", "/orders", "/complaints", "/admin"})
    public String app() {
        return "forward:/index.html";
    }

    @GetMapping("/'")
    public String mistypedRoot() {
        return "redirect:/";
    }
}
