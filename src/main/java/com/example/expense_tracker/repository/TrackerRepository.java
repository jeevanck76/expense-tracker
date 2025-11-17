package com.example.expense_tracker.repository;

import com.example.expense_tracker.model.Tracker;
import com.example.expense_tracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrackerRepository extends JpaRepository<Tracker, Long> {
    List<Tracker> findByOwner(User owner);
}