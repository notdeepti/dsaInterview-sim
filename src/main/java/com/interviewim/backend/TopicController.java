package com.interviewim.backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
public class TopicController {

    private final List<Topic> topics = List.of(
        new Topic(1L, "Arrays & Hashing", 2, "Foundational data structure topic"),
        new Topic(2L, "Two Pointers", 2, "Depends on Arrays"),
        new Topic(3L, "Recursion", 3, "Foundational for Trees and DP"),
        new Topic(4L, "Trees", 4, "Depends on Recursion")
    );

    @GetMapping("/topics")
    public List<Topic> getAllTopics() {
        return topics;
    }

    @GetMapping("/topics/{id}")
    public Topic getTopicById(@PathVariable Long id) {
        Optional<Topic> found = topics.stream()
            .filter(t -> t.getId().equals(id))
            .findFirst();

        return found.orElse(null);
    }
}