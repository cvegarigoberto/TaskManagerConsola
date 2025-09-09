package org.rcv.users;

import org.rcv.users.role.IRole;

public class User implements IUser{
    private String name;
    private IRole rol;
    private String jobTitle;
    private int id;

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public IRole getRole() {
        return rol;
    }

    @Override
    public void setRole(IRole userRole) {
        this.rol = userRole;
    }

    @Override
    public int getId() {
        return this.id;
    }

    @Override
    public void setId(int userId) {
        this.id=userId;
    }

    @Override
    public String getJobTitle() {
        return this.jobTitle;
    }

    @Override
    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

}
