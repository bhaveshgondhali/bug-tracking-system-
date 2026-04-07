package com.bugtracker.service;

import com.bugtracker.dao.BugDAO;
import com.bugtracker.entity.Bug;
import com.bugtracker.entity.User;

public class BugService {

    private BugDAO bugDAO = new BugDAO();

    public void createBug(String title, String desc, String priority) {
        Bug bug = new Bug();
        bug.setTitle(title);
        bug.setDescription(desc);
        bug.setPriority(priority);
        bug.setStatus("OPEN");


        bugDAO.save(bug);
    }

    public void assignBug(Bug bug, User dev) {
        bug.setAssignedTo(dev);
        bug.setStatus("ASSIGNED");
        bugDAO.update(bug);
    }

    public void updateStatus(Bug bug, String status) {
        bug.setStatus(status);
        bugDAO.update(bug);
    }
}
