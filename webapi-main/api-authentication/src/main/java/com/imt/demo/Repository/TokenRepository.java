package com.imt.demo.Repository;

import com.imt.demo.model.Token;
import com.imt.demo.model.User;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

@Service
public class TokenRepository {
    private final MongoTemplate mongoTemplate;

    public TokenRepository(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    public Token findLatestToken(User user) {
        Query query = new Query();
        query.addCriteria(Criteria.where("user").is(user));
        query.with(Sort.by(Sort.Direction.DESC, "creationDate"));

        return mongoTemplate.findOne(query, Token.class);
    }
}
