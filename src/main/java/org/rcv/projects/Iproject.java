package org.rcv.projects;

import org.rcv.tasks.ITask;
import org.rcv.users.IUser;
import org.rcv.users.role.IRole;

import java.util.ArrayList;

public interface Iproject {
    String getName();
    String setName(String name);
    ArrayList<IUser> getUserList();
    void addUser(IUser user);
    void deleteUser(IUser user);
    ArrayList<ITask> getTaskList();
    void addTask(ITask user);
    void deleteTask(IUser user);

}
