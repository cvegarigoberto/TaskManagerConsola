package org.rcv.tasks;

import org.rcv.tasks.taskStatus.IStatus;
import org.rcv.tasks.taskTypes.ITypes;

public interface ITask {
    String getTitle();
    void setTitle(String title);
    void addComment(String comment);
    void setStatus(IStatus status);
    IStatus getStatus();
    void setDescription(String description);
    String getDescription();
    ITypes getType();
    void setType(ITypes type);
}
