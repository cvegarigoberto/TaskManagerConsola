package org.rcv.users.role;

import org.rcv.users.role.permissions.IPermissions;

import java.util.Map;

public interface IRole {
    String getName();
    void setName(String name);
    int getId();
    void setId(int roleId);

}
