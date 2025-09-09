package org.rcv.users;

import org.rcv.users.role.IRole;

public interface IUser {
    String getName();
    void setName(String name);
    IRole getRole();
    void setRole(IRole userRole);
    int getId();
    void setId(int userId);
    String getJobTitle();
    void setJobTitle(String jobTitle);
}
