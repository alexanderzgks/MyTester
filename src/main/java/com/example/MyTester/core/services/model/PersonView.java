package com.example.MyTester.core.services.model;

import com.example.MyTester.core.model.enums.PersonType;

import java.time.Instant;
import java.time.LocalDate;

public record PersonView (
        long personId,
        String firstName,
        String lastName,
        String emailAddress,
        String phoneNumber,
        LocalDate dateOfBirth,
        PersonType type,
        String passwordHash,
        Instant createdAt
)
{ }
