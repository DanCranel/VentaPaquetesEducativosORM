package ec.edu.ups.main;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import ec.edu.ups.model.Categoria;
import ec.edu.ups.model.Cliente;
import ec.edu.ups.model.Instructor;
import ec.edu.ups.model.PaqueteEducativo;
import ec.edu.ups.model.Venta;

import java.time.LocalDate;

public class Principal {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("VentaPU");

        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        Categoria categoria =
                new Categoria(1, "Programación",
                        "Cursos de programación");

        Instructor instructor =
                new Instructor(1, "Juan Pérez",
                        "Java", "juan@correo.com");

        Cliente cliente =
                new Cliente(1, "Daniel",
                        "Morales",
                        "daniel@correo.com",
                        "0999999999");

        PaqueteEducativo paquete =
                new PaqueteEducativo(
                        1,
                        "Java Básico",
                        "Curso introductorio",
                        99.99,
                        40,
                        categoria,
                        instructor);

        Venta venta =
                new Venta(
                        1,
                        LocalDate.now(),
                        99.99,
                        cliente,
                        paquete);

        em.persist(categoria);
        em.persist(instructor);
        em.persist(cliente);
        em.persist(paquete);
        em.persist(venta);

        em.getTransaction().commit();

        System.out.println("Datos guardados correctamente");

        em.close();
        emf.close();
    }
}