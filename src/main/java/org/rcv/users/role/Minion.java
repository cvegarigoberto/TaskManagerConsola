package org.rcv.users.role;

import org.rcv.users.role.permissions.IPermissions;

import java.util.Map;

public class Minion implements IRole{
    private String roleName;
    private int roleId;

    @Override
    public String getName() {
        return roleName;
    }

    @Override
    public void setName(String name) {
        this.roleName = name;
    }

    @Override
    public int getId() {
        return roleId;
    }

    @Override
    public void setId(int roleId) {
        this.roleId = roleId;
    }


}
