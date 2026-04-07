package com.bugtracker.dao;

import com.bugtracker.config.HibernateUtil;
import com.bugtracker.entity.Bug;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class BugDAO {

    public void save(Bug bug) {
        Session session = HibernateUtil.getSession();
        Transaction tx = session.beginTransaction();
        session.save(bug);
        tx.commit();
        session.close();
    }

    public List<Bug> getAllBugs() {
        Session session = HibernateUtil.getSession();
        return session.createQuery("FROM Bug", Bug.class).list();
    }

    public List<Bug> getBugsByUser(int userId) {
        Session session = HibernateUtil.getSession();
        Query<Bug> q = session.createQuery(
                "FROM Bug WHERE assignedTo.id = :id", Bug.class);
        q.setParameter("id", userId);
        return q.list();
    }

    public void update(Bug bug) {
        Session session = HibernateUtil.getSession();
        Transaction tx = session.beginTransaction();
        session.update(bug);
        tx.commit();
        session.close();
    }
}
