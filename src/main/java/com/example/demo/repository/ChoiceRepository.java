package com.example.demo.repository;
import com.example.demo.model.Choice;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ChoiceRepository extends JpaRepository<Choice, Long> {
    List<Choice> findByPollId(Long pollId);
// minor tweak: performance check updates
// minor tweak: performance check updates
}