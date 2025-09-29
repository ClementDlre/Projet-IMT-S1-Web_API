package com.imt.demo.invocation.dao;

import com.imt.demo.invocation.model.Invocation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvocationDao extends MongoRepository<Invocation, Integer> {
}
