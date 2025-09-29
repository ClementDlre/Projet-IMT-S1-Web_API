package com.imt.demo.invocation.service;

import com.imt.demo.invocation.dao.InvocationDao;
import com.imt.demo.invocation.dao.InvocationHistoryDao;
import com.imt.demo.invocation.model.Invocation;
import com.imt.demo.invocation.model.InvocationHistory;
import com.imt.demo.invocation.model.Status;
import com.imt.demo.invocation.model.User;
import com.imt.demo.invocation.request.MonsterCreateRequest;
import com.imt.demo.invocation.utils.RandomCollection;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class InvocationHistoryService {
    private InvocationDao invocationDao;
    private InvocationHistoryDao invocationHistoryDao;
    private MonsterService monsterService;

    public InvocationHistoryService(InvocationDao invocationDao, InvocationHistoryDao invocationHistoryDao, MonsterService monsterService) {
        this.invocationDao = invocationDao;
        this.invocationHistoryDao = invocationHistoryDao;
        this.monsterService = monsterService;
    }

    public InvocationHistory summon(User user) {
        List<Invocation> invocations = invocationDao.findAll();

        RandomCollection randomCollection = new RandomCollection<Invocation>();

        for (Invocation invocation : invocations) {
            System.out.println(invocation.getName());
            randomCollection.add(invocation.getLootRate(), invocation);
        }
        Invocation selected = (Invocation) randomCollection.next();

        InvocationHistory history = new InvocationHistory(user.getId(), selected.getId(), LocalDateTime.now(), Status.PENDING);

        this.invocationHistoryDao.save(history);

        return history;
    }

    public List<InvocationHistory> all() {
        return invocationHistoryDao.findAll();
    }

    public void save(InvocationHistory invocationHistory) {
        this.invocationHistoryDao.save(invocationHistory);
    }


    public Object sendTheInvocationToTheAPI(InvocationHistory invocationHistory) throws IOException {
        Optional<Invocation> invocation = invocationDao.findById(invocationHistory.getInvocationId());

        MonsterCreateRequest monsterCreateRequest = new MonsterCreateRequest();
        monsterCreateRequest.setId(invocationHistory.getId());
        monsterCreateRequest.setPlayerId(invocationHistory.getPlayerId());
        monsterCreateRequest.setName(invocation.get().getName());
        monsterCreateRequest.setHp(invocation.get().getHp());
        monsterCreateRequest.setAtk(invocation.get().getAtk());
        monsterCreateRequest.setDef(invocation.get().getDef());
        monsterCreateRequest.setVit(invocation.get().getVit());
        monsterCreateRequest.setElement(invocation.get().getElement());
        monsterCreateRequest.setSkills(invocation.get().getSkills());
        monsterCreateRequest.setLootRate(invocation.get().getLootRate());
        monsterCreateRequest.setImage(invocation.get().getImage());

        return this.monsterService.createMonster(monsterCreateRequest);
    }

    @Scheduled(fixedDelay = 60000)
    public void distributeReports() {
        List<InvocationHistory> invocationHistories = invocationHistoryDao.findByStatus(Status.RETRY);

        for (InvocationHistory invocationHistory : invocationHistories) {
            try {
                sendTheInvocationToTheAPI(invocationHistory);
                invocationHistory.setStatus(Status.OK);
            } catch (Exception e) {
                System.out.println("Error, unable to send the invocation to the API");
                System.err.println(e.getMessage());
            }
        }
    }

    public InvocationHistory findById(UUID id) {
        return invocationHistoryDao.findById(id);
    }
}
