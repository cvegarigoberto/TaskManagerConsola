package org.rcv.utils;

import org.rcv.SystemManager;

import java.util.HashMap;
import java.util.Map;

public class FakeInfo {
    private static FakeInfo instance;
    private static Map<Integer, String> users;
    private static Map<Integer, String> mainOptionBoss;
    private static Map<Integer, String> mainOptionAdmin;
    private static Map<String, Map<String, String>> roleDataMap;
    private static Map<String, Map<String, String>> userDataMap;

    private FakeInfo(boolean local){
        if(local){
            SystemManager.getInstances().setDisplayOptionUsers(users);
            SystemManager.getInstances().setDisplayMainOptionBoss(mainOptionBoss);
            SystemManager.getInstances().setDisplayMainOptionAdmin(mainOptionAdmin);
            for (Map.Entry<String, Map<String, String>> entry : roleDataMap.entrySet()) {
                String roleKey = entry.getKey();
                Map<String, String> attributes = entry.getValue();

                SystemManager.getInstances().createRoles(roleKey, attributes);

            }

        }
    }

    public static synchronized FakeInfo getInstance(boolean local){
        if(instance == null){
            instance = new FakeInfo(local);
        }
        return instance;
    }

    static {
        users = new HashMap<>();
        users.put(1, "Admin");
        users.put(2, "Boss");
        users.put(3, "Minion");

        roleDataMap = new HashMap<>();
        roleDataMap.put("Admin", Map.of(
                "name", "Admin",
                "id", "1"
        ));
        roleDataMap.put("Boss", Map.of(
                "name", "Boss",
                "id", "2"
        ));
        roleDataMap.put("Minion", Map.of(
                "name", "Minion",
                "id", "3"
        ));

        userDataMap = new HashMap<>();

        userDataMap.put("Minion", Map.of(
                "name", "Jhon Cena",
                "id", "101",
                "jobTitle", "Fighter",
                "roleType", "Minion"
        ));

        userDataMap.put("Boss", Map.of(
                "name", "Undertaker",
                "id", "102",
                "jobTitle", "Fighter king",
                "roleType", "Boss"
        ));

        userDataMap.put("Admin", Map.of(
                "name", "Mistery King",
                "id", "103",
                "jobTitle", "Fighter admin",
                "roleType", "Admin"
        ));

        mainOptionBoss = new HashMap<>();
        mainOptionBoss.put(1, "Crear tarea nueva");
        mainOptionBoss.put(2, "Ver tareas");
        mainOptionBoss.put(3, "Regresar");

        mainOptionAdmin = new HashMap<>();
        mainOptionAdmin.put(1, "Crear usuario");
        mainOptionAdmin.put(2, "Regresar");

    }

}
