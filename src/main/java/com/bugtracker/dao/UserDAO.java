package com.bugtracker.dao;

import com.bugtracker.config.HibernateUtil;
import com.bugtracker.entity.User;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;


public class UserDAO {

    public User login(String username, String password) {
        Session session = HibernateUtil.getSession();
        Query<User> query = session.createQuery(
                "FROM User WHERE username = :u AND password = :p", User.class);

        query.setParameter("u", username);
        query.setParameter("p", password);

        return query.uniqueResult();
    }

    public List<User> getAllUsers() {
        Session session = HibernateUtil.getSession();
        List<User> users = session.createQuery("FROM User", User.class).list();
        session.close();
        return users;
    }
}
