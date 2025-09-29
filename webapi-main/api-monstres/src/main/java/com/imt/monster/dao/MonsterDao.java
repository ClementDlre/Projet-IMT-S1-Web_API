package com.imt.monster.dao;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.imt.monster.model.Monster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MonsterDao extends MongoRepository<Monster, UUID> {
    List<Monster> findByPlayerId(UUID playerId);
}
