package com.example.demo.service;
import com.example.demo.model.Poll;
import com.example.demo.model.Choice;
import com.example.demo.repository.PollRepository;
import com.example.demo.repository.ChoiceRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PollService {
    private final PollRepository pollRepo;
    private final ChoiceRepository choiceRepo;

    public PollService(PollRepository pollRepo, ChoiceRepository choiceRepo) {
        this.pollRepo = pollRepo;
        this.choiceRepo = choiceRepo;
    }

    public Poll createPoll(Poll poll, List<String> choices) {
        poll.setCreatedAt(LocalDateTime.now());
        Poll saved = pollRepo.save(poll);
        for (String c : choices) {
            choiceRepo.save(Choice.builder().pollId(saved.getId()).text(c).votesCount(0).build());
        }
        return saved;
    }

    public List<Poll> getPolls() {
        return pollRepo.findAll();
    }

    public void vote(Long choiceId) {
        Choice c = choiceRepo.findById(choiceId)
                .orElseThrow(() -> new IllegalArgumentException("Choice not found"));
        c.setVotesCount(c.getVotesCount() + 1);
        choiceRepo.save(c);
    }

    public List<Choice> getChoices(Long pollId) {
        return choiceRepo.findByPollId(pollId);
    }
// minor tweak: performance check updates
// minor tweak: performance check updates
}
// minor tweak: update verification rules and configs
