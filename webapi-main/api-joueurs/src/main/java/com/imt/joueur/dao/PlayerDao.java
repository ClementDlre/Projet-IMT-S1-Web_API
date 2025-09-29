package com.imt.joueur.dao;

import com.imt.joueur.model.Player;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PlayerDao extends MongoRepository<Player, UUID> {
    Optional<Player> findById(UUID id);

    Player findByName(String name);
}
