package com.timecapsule.service;

import com.timecapsule.model.Capsule;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CapsuleService {

    private static List<Capsule> capsules = new ArrayList<>();
    private static int idCounter = 1;

    public static Capsule addCapsule(String title,String message,String unlockDate){

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        LocalDateTime unlockTime = LocalDateTime.parse(unlockDate,formatter);

        Capsule capsule = new Capsule(
                idCounter++,
                title,
                message,
                unlockTime,
                "Locked"
        );

        capsules.add(capsule);

        return capsule;
    }

    public static List<Capsule> getCapsules(){
        return capsules;
    }

    public static void deleteCapsule(int id){
        capsules.removeIf(capsule -> capsule.getId() == id);
    }
}