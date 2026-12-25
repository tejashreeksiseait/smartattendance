package com.example.smartattendance;

import jakarta.persistence.*;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private boolean present;
    private int total;
    private int attended;

    public Student() { }
    public Student(String name) { this.name = name; }

    public void mark(boolean here) {
        present = here;
        total++;
        if (here) attended++;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public boolean isPresent() { return present; }
    public int getTotal() { return total; }
    public int getAttended() { return attended; }
    public int getPercentage() { return total == 0 ? 0 : attended * 100 / total; }
    public boolean isLow() { return total > 0 && getPercentage() < 75; }

    public String getMessage() {
        if (total == 0) return "No classes marked yet";
        if (isLow()) return "Warning! Attend regularly. Attend the next "
                + (3 * total - 4 * attended) + " class(es) to reach 75%";
        int canMiss = attended * 4 / 3 - total;
        if (canMiss == 0) return "Good, but don't miss the next class";
        return "Good! You can miss " + canMiss + " class(es)";
    }
}