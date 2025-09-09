package org.rcv.tasks.taskStatus;

public class StatusOpen implements IStatus {
    private String Status;

    StatusOpen(){
        this.Status = "Open";
    }

    @Override
    public String getStatus() {
        return Status;
    }

    @Override
    public boolean isEditable() {
        return true;
    }
}
