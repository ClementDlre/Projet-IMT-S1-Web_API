package com.imt.demo.invocation.controller;

import com.imt.demo.invocation.model.InvocationHistory;
import com.imt.demo.invocation.model.Status;
import com.imt.demo.invocation.model.User;
import com.imt.demo.invocation.service.AuthenticationService;
import com.imt.demo.invocation.service.InvocationHistoryService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/invocation-history")
public class InvocationHistoryController {
    private final InvocationHistoryService InvocationHistoryService;
    private final AuthenticationService authenticationService;

    public InvocationHistoryController(InvocationHistoryService InvocationHistoryService, AuthenticationService authenticationService){
        this.InvocationHistoryService=InvocationHistoryService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> summon(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) throws IOException {
        User user = this.authenticationService.validateAuthentication(authorizationHeader);

        InvocationHistory invocationHistory = InvocationHistoryService.summon(user);

        try {
            Object monsterResponse = InvocationHistoryService.sendTheInvocationToTheAPI(invocationHistory);

            invocationHistory.setStatus(Status.OK);

            InvocationHistoryService.save(invocationHistory);

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(monsterResponse);
        } catch (Exception e) {
            invocationHistory.setStatus(Status.RETRY);

            InvocationHistoryService.save(invocationHistory);

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(e.getMessage());
        }
    }
    @GetMapping()
    public List<InvocationHistory> all(){
        return  InvocationHistoryService.all();
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvocationHistory> getInvocationHistory(@PathVariable UUID id){
        return ResponseEntity.ok(InvocationHistoryService.findById(id));
    }
}
