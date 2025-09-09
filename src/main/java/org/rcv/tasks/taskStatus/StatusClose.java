package org.rcv.tasks.taskStatus;

public class StatusClose implements IStatus{
    private String Status;
    StatusClose(){
        this.Status = "Close";
    }
    @Override
    public String getStatus() {
        return Status;
    }

    @Override
    public boolean isEditable() {
        return false;
    }
}
