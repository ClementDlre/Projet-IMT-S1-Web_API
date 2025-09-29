package com.imt.demo.invocation.dao;

import com.imt.demo.invocation.model.InvocationHistory;
import com.imt.demo.invocation.model.Status;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface InvocationHistoryDao extends MongoRepository<InvocationHistory, Integer> {
    List<InvocationHistory> findByStatus(Status status);

    InvocationHistory findById(UUID id);
}
