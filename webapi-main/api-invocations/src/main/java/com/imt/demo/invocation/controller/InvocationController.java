package com.imt.demo.invocation.controller;

import com.imt.demo.invocation.dao.InvocationDao;
import com.imt.demo.invocation.model.Invocation;
import com.imt.demo.invocation.service.InvocationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.imt.demo.invocation.utils.Json.getMonsterFromJson;

@RestController
@RequestMapping("/invocation")
public class InvocationController {
    private final InvocationService invocationService;
    private final InvocationDao invocationDao;

    public InvocationController(InvocationService invocationService, InvocationDao invocationDao){
        this.invocationService=invocationService;
        this.invocationDao = invocationDao;
    }

    @GetMapping()
    public List<Invocation> all(){
        return  invocationService.all();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Invocation> all(@PathVariable int id){
        return ResponseEntity.ok(invocationDao.findById(id).get());
    }

    @GetMapping("/init")
    public ResponseEntity<String> init() {
        if (!invocationDao.findAll().isEmpty()) {
            System.out.println("Deleting previous data...");
            invocationDao.deleteAll();
        }

        System.out.println("Loading Invocation data...");

        List<Invocation> invocations = getMonsterFromJson();
        invocationDao.saveAll(invocations);

        return ResponseEntity.ok("Init successfully executed");
    }
}
