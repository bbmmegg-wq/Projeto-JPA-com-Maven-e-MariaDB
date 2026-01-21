package aplicacao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import dominio.Pessoa;

public class Programa {

	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
		EntityManager em = emf.createEntityManager();
		
		Pessoa p4 = new Pessoa(null, "Ana Carolina", "anacarolina@gmail.com");
		
		em.getTransaction().begin();
		em.persist(p4);
		em.getTransaction().commit();
		
		
		
		Pessoa p = em.find(Pessoa.class, 2);
		em.getTransaction().begin();
		em.remove(p);
		em.getTransaction().commit();
		
		System.out.println(p);

		System.out.println("Pronto!");

		em.close();
		emf.close();

	}
}
