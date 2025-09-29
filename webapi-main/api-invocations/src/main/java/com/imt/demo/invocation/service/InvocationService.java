package com.imt.demo.invocation.service;

import com.imt.demo.invocation.model.Invocation;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static com.imt.demo.invocation.utils.Json.getMonsterFromJson;

@Service
public class InvocationService {
    Random random = new Random();

    public Invocation summon() {
        List<Invocation> monstres = getMonsterFromJson();

        int summonRate=0;
        for (Invocation monstre : monstres) {
            summonRate += (int) (monstre.getLootRate() * 100);
            monstre.getSkills().forEach(skill -> skill.setCurrentLvl(1));
        }
        int choice = random.nextInt(summonRate)+1;
        System.out.println(choice);

        Invocation res = null;
        double sumMinLootRate = 1;
        double sumMaxLootRate = 0;

        System.out.println("monstres" + monstres);

        for(int i = 0; i<monstres.size(); i++){
            sumMaxLootRate += (monstres.get(i).getLootRate()*100);
            System.out.println("choice>=" + sumMinLootRate);
            System.out.println("choice<=" + sumMaxLootRate);
            if(choice>=(sumMinLootRate) && choice<=(sumMaxLootRate)){
                res = monstres.get(i);
            }
            sumMinLootRate += monstres.get(i).getLootRate()*100;
        }
        return res;
    }

    public List<Invocation> all() {
        List<Invocation> monstres = new ArrayList<>();
        monstres = getMonsterFromJson();
        return monstres;
    }
}
