import models.Pedido;
import models.PedidoLinea;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.math.BigDecimal;

public class Insert {
    static void main() {
        //crea una nueva PedidoLinea asociada al Pedido id=2.

        Session session = HibernateUtil.getSessionFactory().openSession();
        PedidoLinea p2 = new PedidoLinea(BigDecimal.valueOf(518.05), 2, "nintendo switch 2 + juego Pokémon", session.get(Pedido.class, 2L));

        Transaction tx = session.beginTransaction();
        session.persist(p2);

        tx.commit();

        System.out.println("Pedido: "+p2.toString());
        session.close();
        HibernateUtil.shutdown();
    }
}
