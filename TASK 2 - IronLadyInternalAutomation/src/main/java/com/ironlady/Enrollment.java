package com.ironlady;

public class Enrollment {
    private int id;
    private String learnerName;
    private String email;
    private String careerGoal;
    private String program;
    private String status;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLearnerName() { return learnerName; }
    public void setLearnerName(String learnerName) { this.learnerName = learnerName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCareerGoal() { return careerGoal; }
    public void setCareerGoal(String careerGoal) { this.careerGoal = careerGoal; }

    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}