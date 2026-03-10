package com.klef.fsad.exam.fsadexam.main;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

import com.klef.fsad.exam.fsadexam.entity.Service;

public class ClientDemo {
	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction tx = s.beginTransaction();
		Service s1 = new Service("Repair", new Date(), "Pending");
		Service s2 = new Service("mobileRepair", new Date(), "complete");
		Service s3 = new Service("laptopRepair", new Date(), "pending");
		s.persist(s1);
		s.persist(s2);
		s.persist(s3);
		tx.commit();
		s.close();
		
		String hql = "update Service set name=:n,status=:s where id=:id";
		s=sf.openSession();
		Transaction tx1=s.beginTransaction();
		MutationQuery query = s.createMutationQuery(hql);
		query.setParameter("n", "Network Repair");
		query.setParameter("s", "Completed");
		query.setParameter("id", 1);
		int res = query.executeUpdate();
		System.out.println("request starus:"+res);
		tx1.commit();
		s.close();

	}
}
