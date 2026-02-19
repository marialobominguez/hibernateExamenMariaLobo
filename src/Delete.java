import models.PedidoLinea;
import org.hibernate.*;
import util.HibernateUtil;

public class Delete {
    static void main() {
        //elimina una línea por id.
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();


            // Recuperar linea pedido
            PedidoLinea pl = session.get(PedidoLinea.class, 4L);


            if (pl != null) {
                // Eliminar linea pedido
                session.remove(pl);
                tx.commit();


                System.out.println("Línea pedido eliminada");
            }else{
                System.out.println("Línea pedido NO encontrada");
            }


        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

}
