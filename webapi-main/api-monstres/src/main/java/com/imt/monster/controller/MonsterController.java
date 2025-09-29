package com.imt.monster.controller;

import com.imt.monster.dto.MonsterDto;
import com.imt.monster.dto.SkillDto;
import com.imt.monster.exception.MyCustomException;
import com.imt.monster.exception.NotAllowedException;
import com.imt.monster.exception.UnauthenticatedException;
import com.imt.monster.model.Skill;
import com.imt.monster.model.User;
import com.imt.monster.request.MonsterCreateRequest;
import com.imt.monster.request.MonsterUpdateRequest;
import com.imt.monster.service.AuthenticationService;
import com.imt.monster.service.MonsterService;
import com.imt.monster.model.Monster;

import jakarta.validation.Valid;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin
@RequestMapping("/monster")
public class MonsterController {
    
    private final MonsterService monsterService;
    private final AuthenticationService authenticationService;
    public MonsterController(MonsterService monsterService, AuthenticationService authenticationService) {
        this.monsterService = monsterService;
        this.authenticationService = authenticationService;
    }

    @GetMapping("/me")
    public ResponseEntity<List<MonsterDto>> getMonsters(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) throws IOException {
        User user = this.authenticationService.validateAuthentication(authorizationHeader);

        List<MonsterDto> monsterList = monsterService.getMonsterListByPlayerId(user.getId()).stream()
                .map(MonsterDto::from)
                .toList();

        return ResponseEntity.ok(monsterList);
    }
    
    @GetMapping("/{monsterId}")
    public ResponseEntity<MonsterDto> getMonster(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader, @PathVariable UUID monsterId) throws ChangeSetPersister.NotFoundException, IOException {
        User user = this.authenticationService.validateAuthentication(authorizationHeader);

        Monster monster = monsterService.getMonster(monsterId);

        if (!monster.getPlayerId().equals(user.getId())) {
            throw new NotAllowedException();
        }

        return ResponseEntity.ok(MonsterDto.from(monster));
    }

    @DeleteMapping("/{monsterId}")
    public ResponseEntity deleteMonster(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader, @PathVariable UUID monsterId) throws ChangeSetPersister.NotFoundException, IOException {
        User user = this.authenticationService.validateAuthentication(authorizationHeader);

        Monster monster = monsterService.getMonster(monsterId);

        if (!monster.getPlayerId().equals(user.getId())) {
            throw new NotAllowedException();
        }

        monsterService.deleteMonster(monsterId);

        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<MonsterDto>> getAllMonsters(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) throws IOException {
        User user = this.authenticationService.validateAuthentication(authorizationHeader);

        List<Monster> createdMonster = monsterService.getMonsterList(user.getId());

        return ResponseEntity.ok(createdMonster.stream()
                .map(MonsterDto::from)
                .toList());
    }

    @PostMapping
    public ResponseEntity<MonsterDto> createMonster(@Valid @RequestBody MonsterCreateRequest monsterCreateRequest) throws IOException {
        System.out.println("Creating monster: " + monsterCreateRequest);
        Monster monster = new Monster(
                monsterCreateRequest.getPlayerId(),
                monsterCreateRequest.getName(),
                monsterCreateRequest.getElement(),
                monsterCreateRequest.getHp(),
                monsterCreateRequest.getAtk(),
                monsterCreateRequest.getDef(),
                monsterCreateRequest.getVit(),
                monsterCreateRequest.getSkills().stream()
                        .map(SkillDto::toSkill)
                        .toList(),
                monsterCreateRequest.getImage(),
                0,
                1,
                1
        );

        Monster createdMonster = monsterService.createMonster(monster);

        return ResponseEntity.ok(MonsterDto.from(createdMonster));
    }

    @GetMapping("/{id}/skills/{skillId}")
    public ResponseEntity incrementSkill(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader, @PathVariable UUID id, @PathVariable int skillId) throws IOException {
        User user = this.authenticationService.validateAuthentication(authorizationHeader);
        Monster monster = this.monsterService.getMonster(id);

        if (!user.getId().equals(monster.getPlayerId())) {
            System.out.println("User is not the owner of the monster");
            System.out.println("User id: " + user.getId());
            System.out.println("Monster owner id: " + monster.getPlayerId());
            throw new NotAllowedException();
        }

        if (monster.getAvailableSkillPoints() <= 0) {
            System.out.println("No skill points available");
            throw new MyCustomException(400, "No skill points available");
        }

        Skill skill = monster.getSkills().get(skillId-1);

        if (skill.getCurrentLvl() == skill.getLvlMax()) {
            System.out.println("Skill is already at max level");
            throw new MyCustomException(400, "Skill is already at max level");
        }

        skill.setCurrentLvl(skill.getCurrentLvl() + 1);
        monster.setAvailableSkillPoints(monster.getAvailableSkillPoints() - 1);
        monsterService.saveMonster(monster);

        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<MonsterDto> updateMonster(@Valid @RequestBody MonsterUpdateRequest monsterUpdateRequest, @PathVariable UUID id, @RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) throws IOException {
        // For now only handle the name update
        User user = this.authenticationService.validateAuthentication(authorizationHeader);
        if(!user.getId().equals(id)) throw new NotAllowedException();

        Monster m = monsterService.getMonster(id);
        m.setName(monsterUpdateRequest.getName());

        monsterService.saveMonster(m);

        return ResponseEntity.ok(MonsterDto.from(m));
    }

    //TODO: Add a endpoint to give XP to the monster
}