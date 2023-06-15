package com.example.demo.controller;
import com.example.demo.model.Poll;
import com.example.demo.model.Choice;
import com.example.demo.service.PollService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/polls")
public class PollController {
    private final PollService service;

    public PollController(PollService service) {
        this.service = service;
    }

    @GetMapping
    public List<Poll> getPolls() {
        return service.getPolls();
    }

    @PostMapping
    public Poll create(@RequestBody Poll poll, @RequestParam List<String> choices) {
        return service.createPoll(poll, choices);
    }

    @PostMapping("/vote/{choiceId}")
    public void vote(@PathVariable Long choiceId) {
        service.vote(choiceId);
    }

    @GetMapping("/{pollId}/choices")
    public List<Choice> getChoices(@PathVariable Long pollId) {
        return service.getChoices(pollId);
    }
// minor tweak: performance check updates
// minor tweak: performance check updates
}
// minor tweak: update verification rules and configs
