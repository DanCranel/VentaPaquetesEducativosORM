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
import java.util.List;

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

        System.out.println("=== DATOS GUARDADOS CORRECTAMENTE ===");

        // CONSULTA 1 - FILTRO

        System.out.println("\n=== CONSULTA 1: FILTRO POR CLIENTE ===");

        List<Venta> ventasCliente = em.createQuery(
                "SELECT v FROM Venta v WHERE v.cliente.nombre = :nombre",
                Venta.class)
                .setParameter("nombre", "Daniel")
                .getResultList();

        for (Venta v : ventasCliente) {
            System.out.println("Venta ID: "
                    + v.getIdVenta()
                    + " | Total: $"
                    + v.getTotal());
        }

        // CONSULTA 2 - ORDENAMIENTO

        System.out.println("\n=== CONSULTA 2: PAQUETES ORDENADOS POR PRECIO ===");

        List<PaqueteEducativo> paquetesOrdenados = em.createQuery(
                "SELECT p FROM PaqueteEducativo p ORDER BY p.precio DESC",
                PaqueteEducativo.class)
                .getResultList();

        for (PaqueteEducativo p : paquetesOrdenados) {
            System.out.println(
                    p.getNombre()
                    + " | Precio: $"
                    + p.getPrecio());
        }

        // CONSULTA 3 - PAGINACIÓN

        System.out.println("\n=== CONSULTA 3: PAGINACIÓN ===");

        List<PaqueteEducativo> pagina = em.createQuery(
                "SELECT p FROM PaqueteEducativo p",
                PaqueteEducativo.class)
                .setFirstResult(0)
                .setMaxResults(5)
                .getResultList();

        for (PaqueteEducativo p : pagina) {
            System.out.println("Paquete: "
                    + p.getNombre());
        }

        em.close();
        emf.close();
    }
}