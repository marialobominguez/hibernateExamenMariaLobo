import org.hibernate.*;
import util.HibernateUtil;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class TotalPedido {
    static void main() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            // Consulta que devuelve Object[] -> NO ME VA
            String hql = "SELECT l.pedido.id, SUM(l.cantidad * l.precioUnitario)\n" +
                    "FROM PedidoLinea l\n" +
                    "WHERE l.pedido.estado <> :estadoExcluido\n" +
                    "GROUP BY l.pedido.id\n" +
                    "ORDER BY l.pedido.id";

            BigDecimal totalPedidosNoExcluidos = session
                    .createQuery(hql, BigDecimal.class)
                    .setParameter("estadoExcluido", "EXCLUIDO")
                    .getSingleResult();

            System.out.println("Total precio pedidos no excluidos: "+totalPedidosNoExcluidos);


        }
}
}
