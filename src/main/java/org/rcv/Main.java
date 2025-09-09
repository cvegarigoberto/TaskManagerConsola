package org.rcv;

import org.rcv.utils.FakeInfo;

public class Main {
    public static void main(String[] args) {

        FakeInfo.getInstance(true);

        SystemManager manager = SystemManager.getInstances();

        manager.
                welcomeToApp().
                displayMessageKindOfUser().
                displayKindOfUsers();

        manager.displayMainSelection(manager.scannerIntUser());

        manager.scannerClose();
    }

}