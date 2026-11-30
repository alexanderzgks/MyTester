package com.example.MyTester.core.repository;

import com.example.MyTester.core.model.Client;
import com.example.MyTester.core.model.enums.FitnessLevel;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    // Ο client που αντιστοιχεί σε ένα person (1-1)
    Optional<Client> findByPerson_PersonId(Long personId);

    // Έλεγχος πριν δημιουργήσεις client, για να μη χτυπήσει το uk_client_person_id
    boolean existsByPerson_PersonId(Long personId);

    // Όλοι οι clients ενός επιπέδου
    List<Client> findByFitnessLevel(FitnessLevel fitnessLevel);

}
