package org.rcv;

import org.rcv.users.IUser;
import org.rcv.users.UserFactory;
import org.rcv.users.role.IRole;
import org.rcv.users.role.RoleFactory;
import org.rcv.utils.Constants;
import org.rcv.utils.observer.NewsAgency;
import org.rcv.utils.observer.NewsChannel;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SystemManager {
    private static SystemManager instances;
    private NewsAgency applicationAgency;
    private Map<Integer, String> displayOptionUsers;
    private Map<Integer, String> displayMainOptionBoss;
    private Map<Integer, String> displayMainOptionAdmin;
    private Map<Integer, String> displayMainOptionMinion;
    private Map<String, Runnable> viewOptionMap;
    private Map<String, IRole> roles;
    private Map<Integer, IUser> users;
    private Scanner scanner;

    public void scannerClose(){
        scanner.close();
    }

    private SystemManager(){
        this.scanner = new Scanner(System.in);
        initNotification();
        displayOptionUsers = new HashMap<>();
        displayMainOptionBoss = new HashMap<>();
        displayMainOptionAdmin = new HashMap<>();
        displayMainOptionMinion = new HashMap<>();
        viewOptionMap = new HashMap<>();
        roles = new HashMap<>();
        users = new HashMap<>();
        setMainSelection();
    }

    private void initNotification(){
        applicationAgency = new NewsAgency();
        NewsChannel applicationChannel = new NewsChannel();
        applicationAgency.registerObserver(applicationChannel);

    }

    public static synchronized SystemManager getInstances() {
        if(instances == null){
            instances = new SystemManager();
        }
        return instances;
    }

    public SystemManager welcomeToApp(){
        applicationAgency.setNews(Constants.LOGIN_MESSAGE);
        return this;
    }

    public SystemManager displayMessageKindOfUser(){
        System.out.println(Constants.MAIN_WELCOME_MESSAGE);
        return this;
    }

    public SystemManager displayKindOfUsers(){
        for (Map.Entry<Integer, String> entry : displayOptionUsers.entrySet()) {
            System.out.println(entry.getKey() + ". " + entry.getValue());
        }
        return this;
    }

    public void printMessage(String message){
        System.out.print(message);
    }

    public int scannerIntUser(){
        return scanner.nextInt();
    }

    public void createUsers(String key, Map<String, String> data){
        users.put(users.size() + 1, UserFactory.getUser(key, data));
    }

    public void createRoles(String key, Map<String, String> data){
        roles.put(key,RoleFactory.getRole(key, data));
    }

    public void displayBossViewMainOptions(){
        for (Map.Entry<Integer, String> entry : displayMainOptionBoss.entrySet()) {
            System.out.println(entry.getKey() + ". " + entry.getValue());
        }
    }

    public void displayAdminViewMainOptions(){
        for (Map.Entry<Integer, String> entry : displayMainOptionAdmin.entrySet()) {
            System.out.println(entry.getKey() + ". " + entry.getValue());
        }
    }

    public void displayMinionViewMainOptions(){
        for (Map.Entry<Integer, String> entry : displayMainOptionMinion.entrySet()) {
            System.out.println(entry.getKey() + ". " + entry.getValue());
        }
    }


    /*public void confirmReservation(){
        double amount = ServicesManager.getInstance().getDewllingMap().get(this.MySelection).getCostPerDay() * ServicesManager.getInstance().servicesDays();
        applicationAgency.setNews(Constants.SELECTION_MESSAGE + ServicesManager.getInstance().getDewllingMap().get(this.MySelection).toString());
        applicationAgency.setNews(Constants.SELECTION_MESSAGE + amount + " Como precio total. ");
    }*/

    public void setMainSelection(){
        viewOptionMap.put("Admin", this::displayAdminViewMainOptions);
        viewOptionMap.put("Boss", this::displayBossViewMainOptions);
        viewOptionMap.put("Minion", this::displayMinionViewMainOptions);
    }

    public void displayMainSelection(int option){
        System.out.println("Has seleccionado al usuario " + displayOptionUsers.get(option) + ", Ahora elige una opcion: ");
        viewOptionMap.get(displayOptionUsers.get(option)).run();
    }

    public void setDisplayOptionUsers(Map<Integer, String> user){
        this.displayOptionUsers = user;
    }

    public void setDisplayMainOptionBoss(Map<Integer, String> mainOptionBoss){
        this.displayMainOptionBoss = mainOptionBoss;
    }

    public void setDisplayMainOptionAdmin(Map<Integer, String> mainOptionAdmin){
        this.displayMainOptionAdmin = mainOptionAdmin;
    }

}
