package org.rcv.users.role.permissions;

import java.util.Map;

public interface IPermissions {
    String getName();
    void setName(String name);
    Map<Integer, String> getAccessibility();
    void setAccessibility(Map<Integer, String> accessibility);
}
