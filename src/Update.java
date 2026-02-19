import models.Pedido;
import models.PedidoLinea;
import org.hibernate.*;
import util.HibernateUtil;

public class Update {
    static void main() {
        //cambia la cantidad de una línea por id.
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession();){
            // Iniciar transacción
            tx = session.beginTransaction();


            // 1. Recuperar producto existente
            PedidoLinea pl = session.get(PedidoLinea.class, 2L);


            if (pl != null) {
                // 2. Modificar propiedades
                pl.setCantidad(18);


                // 3. Confirmar transacción
                // Hibernate detecta cambios automáticamente (dirty checking)
                tx.commit();


                System.out.println("Línea pedido actualizada: " + pl.toString());
            } else {
                System.out.println("Línea pedido no encontrada");
            }


        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

}
