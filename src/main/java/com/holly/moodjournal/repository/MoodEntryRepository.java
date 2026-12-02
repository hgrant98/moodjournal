package com.holly.moodjournal.repository;

import com.holly.moodjournal.model.MoodEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MoodEntryRepository extends JpaRepository<MoodEntry, Long> {

    List<MoodEntry> findByEntryDateBetweenOrderByEntryDateAsc(LocalDate start, LocalDate end);
}
