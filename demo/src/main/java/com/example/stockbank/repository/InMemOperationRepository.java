package com.example.stockbank.repository;

import com.example.stockbank.model.Operation;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemOperationRepository {
    List<Operation> operations = new ArrayList<>();

    public List<Operation> getAll() {
        return operations;
    }

    public void save(Operation operation){
        operations.add(operation);
    }
}
