package com.cg.service;

import com.cg.entity.Loan;
import com.cg.exception.*;
import com.cg.repo.LoanRepo;
import com.cg.repository.LoanRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LoanServiceTest {

    @Mock
    private LoanRepo repo;

    @InjectMocks
    private LoanServiceImpl service;

    private Loan loan;

    @BeforeEach
    void setup() {
        loan = new Loan();
        loan.setId(1L);
        loan.setApplicantName("Rahul");
        loan.setLoanAmount(250000);
        loan.setStatus("PENDING");
    }
}