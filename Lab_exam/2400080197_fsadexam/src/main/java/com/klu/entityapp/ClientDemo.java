package com.klu.entityapp;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;


import com.klu.entity.Transport;

public class ClientDemo {
	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session s = sf.openSession();
		Transaction tx = s.beginTransaction();
		Transport transport1 = new Transport();
		transport1.setName("Ramu");
		transport1.setDate("13-3-26");
		transport1.setStatus("Travelling via Bus");
		s.persist(transport1);
		Transport transport2 = new Transport();
		transport2.setName("Raju");
		transport2.setDate("13-3-26");
		transport2.setStatus("Travelling via Car");
		s.persist(transport2);
		
		tx.commit();
		String hql = "from Transport";
		Query<Transport>  query = s.createQuery(hql, Transport.class);
		List<Transport> result = query.getResultList();
		for(Transport t : result) {
			System.out.println(t.getName() + "\t" +  t.getDate() + "\t" + t.getStatus() + "\t" + t.getId());
			
		}
		s.close();
		sf.close();
		
	}

}
