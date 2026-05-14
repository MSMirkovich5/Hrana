import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("restaurant");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        Meal meal1 = new Meal();
        meal1.setName("Rižoto");

        Ingredient ingredient1 = new Ingredient();
        ingredient1.setName("Riža");
        ingredient1.setMeal(meal1);

        Ingredient ingredient2 = new Ingredient();
        ingredient2.setName("Piletina");
        ingredient2.setMeal(meal1);

        meal1.getIngredients().add(ingredient1);
        meal1.getIngredients().add(ingredient2);

        em.persist(meal1);
        em.persist(ingredient1);
        em.persist(ingredient2);

        tx.commit();

        List<Meal> meals = em.createQuery("SELECT m FROM Meal m",Meal.class).getResultList();
        for (Meal meal : meals) {
            System.out.println(meal.getName() + " se sastoji od: " + meal.getIngredients());
        }
        em.close();
        emf.close();
    }
}
