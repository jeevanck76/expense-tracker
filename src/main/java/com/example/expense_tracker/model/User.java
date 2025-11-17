package com.example.expense_tracker.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    // true -> above or equal 75000, false -> below
    private boolean salaryAbove;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Tracker> trackers = new HashSet<>();

    public User() {
    }

    public User(String username, String password, boolean salaryAbove) {
        this.username = username;
        this.password = password;
        this.salaryAbove = salaryAbove;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isSalaryAbove() {
        return salaryAbove;
    }

    public void setSalaryAbove(boolean salaryAbove) {
        this.salaryAbove = salaryAbove;
    }

    public Set<Tracker> getTrackers() {
        return trackers;
    }

    public void setTrackers(Set<Tracker> trackers) {
        this.trackers = trackers;
    }

    public void addTracker(Tracker t) {
        trackers.add(t);
        t.setOwner(this);
    }

    public void removeTracker(Tracker t) {
        trackers.remove(t);
        t.setOwner(null);
    }
}
