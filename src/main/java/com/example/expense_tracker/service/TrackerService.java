package com.example.expense_tracker.service;

import com.example.expense_tracker.model.Tracker;
import com.example.expense_tracker.model.User;
import com.example.expense_tracker.repository.TrackerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrackerService {

    private final TrackerRepository trackerRepository;

    public TrackerService(TrackerRepository trackerRepository) {
        this.trackerRepository = trackerRepository;
    }

    public void createTracker(User owner, String name, double amount) {
        Tracker tracker = new Tracker(name, amount);
        tracker.setOwner(owner);
        trackerRepository.save(tracker);
    }

    public List<Tracker> findByOwner(User owner) {
        return trackerRepository.findByOwner(owner);
    }
}