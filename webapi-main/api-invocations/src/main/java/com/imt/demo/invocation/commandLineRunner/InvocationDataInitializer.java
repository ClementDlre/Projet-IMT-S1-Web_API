package com.imt.demo.invocation.commandLineRunner;

import com.imt.demo.invocation.dao.InvocationDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class InvocationDataInitializer implements CommandLineRunner {
    @Autowired
    final private InvocationDao invocationDao;

    public InvocationDataInitializer(InvocationDao invocationDao) {
        this.invocationDao = invocationDao;
    }

    @Override
    public void run(String... args) throws Exception {
//        System.out.println("Loading Invocation data...");
//
//        if (invocationDao.findAll().isEmpty()) {
//            System.out.println("Loading Invocation data...");
//            List<Invocation> invocations = getMonsterFromJson();
//            System.out.println(invocations);
//            invocationDao.saveAll(invocations);
//        }
    }
}
