package com.example.MyTester.core.repository;

import com.example.MyTester.core.model.Client;
import com.example.MyTester.core.model.Goal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GoalRepository extends JpaRepository<Goal, Long> {
    // Όλα τα goals ενός client, τα πιο πρόσφατα πρώτα
    List<Goal> findByClientOrderByCreatedAtDesc(Client client);

    // Το ίδιο, αλλά με το id του client (χωρίς να φορτώσεις τον Client)
    List<Goal> findByClient_ClientIdOrderByCreatedAtDesc(Long clientId);

    // Ένα goal μόνο αν ανήκει σε αυτόν τον client (χρήσιμο για έλεγχο πρόσβασης)
    Optional<Goal> findByGoalIdAndClient_ClientId(Long goalId, Long clientId);

    // Πόσα goals έχει ένας client
    long countByClient_ClientId(Long clientId);
}
