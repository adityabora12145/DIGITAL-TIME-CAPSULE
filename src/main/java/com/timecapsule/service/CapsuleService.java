package com.timecapsule.service;

import com.timecapsule.dao.CapsuleDAO;
import com.timecapsule.model.Capsule;
import com.timecapsule.security.PasswordUtils;

import java.util.List;

public class CapsuleService {

    public static Capsule addCapsule(String title, String message,
                                     String unlockDate, String password,
                                     String filePath) {

        String passwordHash = null;

        if(password != null && !password.isEmpty()){
            passwordHash = PasswordUtils.hashPassword(password);
        }

        return CapsuleDAO.insertCapsule(
                title,
                message,
                unlockDate,
                passwordHash,
                filePath
        );
    }

    public static List<Capsule> getCapsules(){
        return CapsuleDAO.getAllCapsules();
    }

    public static void deleteCapsule(int id){
        CapsuleDAO.deleteCapsule(id);
    }

    public static void updateCapsule(int id, String title, String message,
                                     String unlockDate, String password,
                                     String filePath) {

        String passwordHash = null;

        if(password != null && !password.isEmpty()){
            passwordHash = PasswordUtils.hashPassword(password);
        }

        CapsuleDAO.updateCapsule(
                id,
                title,
                message,
                unlockDate,
                passwordHash,
                filePath
        );
    }

    public static void unlockCapsule(int id){
        CapsuleDAO.unlockCapsule(id);
    }
}