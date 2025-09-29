package com.imt.joueur.controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.imt.joueur.builder.PlayerBuilder;
import com.imt.joueur.dto.PlayerDto;
import com.imt.joueur.exception.ConflictException;

import com.imt.joueur.exception.ErrorResponse;
import com.imt.joueur.exception.PlayerDoNotExistException;
import com.imt.joueur.model.Player;
import com.imt.joueur.model.User;
import com.imt.joueur.request.PlayerRequest;
import com.imt.joueur.service.AuthenticationService;
import com.imt.joueur.service.InvocationService;
import com.imt.joueur.service.MonsterService;
import com.imt.joueur.service.PlayerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.UUID;

@RestController
@CrossOrigin
@RequestMapping("/player")
public class PlayerController {

    private final PlayerService playerService;
    private final AuthenticationService authenticationService;
    private final MonsterService monsterService;
    private final InvocationService invocationService;

    public PlayerController(PlayerService playerService, AuthenticationService authenticationService, MonsterService monsterService, InvocationService invocationService) {
        this.playerService = playerService;
        this.authenticationService = authenticationService;
        this.monsterService = monsterService;
        this.invocationService = invocationService;
    }

    @PostMapping("/create")
    public ResponseEntity<PlayerDto> createPlayer(@Valid @RequestBody PlayerRequest playerRequest) throws IOException {
        System.out.println(playerRequest)
        ;
        if (playerService.getPlayerByName(playerRequest.getName()) != null) {
            System.out.println("Player already exists");
            throw new ConflictException();
        }

        User user = this.authenticationService.signup(playerRequest);

        Player player =  new PlayerBuilder()
                .setId(user.getId())
                .setName(user.getName())
                .build();

        return ResponseEntity.ok(PlayerDto.from(playerService.createPlayer(player)));
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginPlayer(@Valid @RequestBody PlayerRequest playerRequest) throws IOException {
        return ResponseEntity
                .status(200)
                .contentType(MediaType.APPLICATION_JSON)
                .body(this.authenticationService.login(playerRequest));
    }

    @GetMapping("/me")
    public ResponseEntity<PlayerDto> me(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) throws Exception {
        User user = this.authenticationService.validateAuthentication(authorizationHeader);
        Player player = playerService.getPlayerByUUID(user.getId());

        if (player == null) {
            throw new PlayerDoNotExistException();
        }

        return ResponseEntity.ok(PlayerDto.from(player));
    }

    @GetMapping("/me/monsters")
    public ResponseEntity<?> getPlayerMonsters(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) throws IOException {
        User user = this.authenticationService.validateAuthentication(authorizationHeader);
        Player player = playerService.getPlayerByUUID(user.getId());

        if (player == null) {
            throw new PlayerDoNotExistException();
        }

        String monsterResponse = this.monsterService.getMonster(authorizationHeader);

        return ResponseEntity
                .status(HttpStatus.OK) // Set status to OK
                .contentType(MediaType.APPLICATION_JSON) // Ensure JSON response
                .body(monsterResponse); // Body containing the monster details (converted to JSON automatically)
    }

    @GetMapping("/me/invoke")
    public ResponseEntity<?> invoke(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) throws IOException {
        User user = this.authenticationService.validateAuthentication(authorizationHeader);
        Player player = playerService.getPlayerByUUID(user.getId());

        if (player == null) {
            throw new PlayerDoNotExistException();
        }

        String monsterResponse = this.invocationService.invoke(authorizationHeader);
        return ResponseEntity
                .status(HttpStatus.OK) // Set status to OK
                .contentType(MediaType.APPLICATION_JSON) // Ensure JSON response
                .body(monsterResponse); // Body containing the monster details (converted to JSON automatically)
    }

    @GetMapping("/me/level")
    public double getPlayerLevelById(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) throws Exception {
        User user = this.authenticationService.validateAuthentication(authorizationHeader);
        Player player = playerService.getPlayerByUUID(user.getId());

        if (player == null) {
            throw new PlayerDoNotExistException();
        }

        return playerService.getPlayerLevelByUUID(user.getId());
    }

    @PutMapping("/me/updateXP")
    public ResponseEntity<Player> updateXp(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader, @RequestBody double xp) throws Exception {
        User user = this.authenticationService.validateAuthentication(authorizationHeader);
        Player player = playerService.getPlayerByUUID(user.getId());
        if (player == null) {
            throw new PlayerDoNotExistException();
        }

        return ResponseEntity.ok(playerService.updatePlayerXp(user.getId(),xp));

    }

    @DeleteMapping("/me/delete")
    public String deleteMonster(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader, @RequestBody UUID idMonster) throws Exception{
        User user = this.authenticationService.validateAuthentication(authorizationHeader);
        Player player = playerService.getPlayerByUUID(user.getId());
        if (player == null) {
            throw new PlayerDoNotExistException();
        }
        return monsterService.delete(authorizationHeader,idMonster);
    }
}
