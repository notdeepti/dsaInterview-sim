package com.interviewim.backend;

    public class Topic{
    private Long id;
    private String name;
    private int complexityScore;
    private String description;

    public Topic(Long id, String name, int complexityScore, String description) {
        this.id = id;
        this.name = name;
        this.complexityScore = complexityScore;
        this.description = description;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getComplexityScore() { return complexityScore; }
    public String getDescription() { return description; }
    }