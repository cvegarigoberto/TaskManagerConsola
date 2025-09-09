package org.rcv.tasks;

import org.rcv.tasks.taskStatus.IStatus;
import org.rcv.tasks.taskTypes.ITypes;

import java.util.ArrayList;

public class ManualTask implements ITask{
    private String title;
    private ArrayList<String> comments;
    private IStatus status;
    private String description;
    private ITypes type;

    @Override
    public String getTitle() {
        return this.title;
    }

    @Override
    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public void addComment(String comment) {
        comments.add(comment);
    }

    @Override
    public void setStatus(IStatus status) {
        this.status = status;
    }

    @Override
    public IStatus getStatus() {
        return this.status;
    }

    @Override
    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String getDescription() {
        return this.description;
    }

    @Override
    public ITypes getType() {
        return this.type;
    }

    @Override
    public void setType(ITypes type) {
        this.type = type;
    }
}
