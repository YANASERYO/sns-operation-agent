package com.yanase.snsagent.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.yanase.snsagent.dto.SnsPostRequest;
import com.yanase.snsagent.dto.SnsPostResponse;
import com.yanase.snsagent.entity.SnsPost;
import com.yanase.snsagent.service.SnsAgentService;

@Controller
public class SnsPostController {

    private final SnsAgentService snsAgentService;

    public SnsPostController(SnsAgentService snsAgentService) {
        this.snsAgentService = snsAgentService;
    }

    @GetMapping("/sns/new")
    public String newPost(Model model) {
        model.addAttribute("snsPostRequest", new SnsPostRequest());
        return "sns/new";
    }

    @PostMapping("/sns/generate")
    public String generate(SnsPostRequest request, Model model) {

        SnsPostResponse response = snsAgentService.generatePost(request);

        model.addAttribute("request", request);
        model.addAttribute("response", response);

        return "sns/result";
    }
    
    @GetMapping("/sns/list")
    public String list(Model model) {

        List<SnsPost> posts = snsAgentService.findAllPosts();

        model.addAttribute("posts", posts);

        return "sns/list";
    }
    @GetMapping("/sns/{id}")
    public String detail(@PathVariable Long id, Model model) {

        SnsPost post = snsAgentService.findPostById(id);

        model.addAttribute("post", post);

        return "sns/detail";
    }
}