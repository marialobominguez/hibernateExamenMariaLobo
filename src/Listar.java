import models.Pedido;
import models.PedidoLinea;
import org.hibernate.Session;
import util.HibernateUtil;

import java.util.List;

public class Listar {
    static void main() {
        //lista todas las líneas de un pedido (por pedido_id) ordenadas por producto.
        Session session = HibernateUtil.getSessionFactory().openSession();
        Pedido p = session.get(Pedido.class, 2L);

        if(p!= null){
            System.out.println("Pedido encontrado: "+p.toString());
        }else{
            System.out.println("Pedido no encontrado");
        }

        List<PedidoLinea> lineas = session
                .createQuery("FROM PedidoLinea l WHERE l.pedido = :pedidoBuscar ORDER BY l.id", PedidoLinea.class)
                .setParameter("pedidoBuscar", p)
                .list();

        System.out.println("Líneas del pedido "+p.getId()+":");
        for (PedidoLinea pl : lineas){
            System.out.println(pl.toString());
        }
    }
}
