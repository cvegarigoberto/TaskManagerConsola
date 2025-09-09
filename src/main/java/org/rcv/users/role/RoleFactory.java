package org.rcv.users.role;

import java.util.Map;
import java.util.function.Function;

public class RoleFactory {
    private static final Map<String, Function<Map<String, String>, IRole>> roleMap = Map.of(
            "admin", RoleFactory::createAdmin,
            "boss", RoleFactory::createBoss,
            "minion", RoleFactory::createMinion
    );

    public static IRole getRole(String type, Map<String, String> data) {
        Function<Map<String, String>, IRole> creator = roleMap.get(type.toLowerCase());
        if (creator == null) {
            throw new IllegalArgumentException("Tipo de rol desconocido: " + type);
        }
        return creator.apply(data);
    }

    private static IRole createAdmin(Map<String, String> data) {
        Admin admin = new Admin();
        admin.setName(data.get("name"));
        admin.setId(Integer.parseInt(data.get("id")));
        return admin;
    }

    private static IRole createBoss(Map<String, String> data) {
        Boss boss = new Boss();
        boss.setName(data.get("name"));
        boss.setId(Integer.parseInt(data.get("id")));
        return boss;
    }

    private static IRole createMinion(Map<String, String> data) {
        Minion minion = new Minion();
        minion.setName(data.get("name"));
        minion.setId(Integer.parseInt(data.get("id")));
        return minion;
    }

}
