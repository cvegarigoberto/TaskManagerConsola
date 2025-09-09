package org.rcv.taskManage;

public class TaskManager {
    private static TaskManager instances;

    private TaskManager(){

    }

    public static synchronized TaskManager getInstance(){
        if(instances == null){
            instances = new TaskManager();
        }
        return instances;
    }

    public void createNewTask(){

    }
}
