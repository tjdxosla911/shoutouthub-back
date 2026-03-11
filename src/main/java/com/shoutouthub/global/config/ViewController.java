package com.shoutouthub.global.config;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/view")
public class ViewController {

    @GetMapping
    public String home() {
        return "home";
    }

    @GetMapping("/campaigns")
    public String campaigns() {
        return "campaigns";
    }

    @GetMapping("/campaigns/{id}")
    public String campaignDetail(@PathVariable Long id) {
        return "campaign-detail";
    }

    @GetMapping("/influencers")
    public String influencers() {
        return "influencers";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
}
