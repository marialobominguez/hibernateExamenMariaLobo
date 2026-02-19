import models.Pedido;
import org.hibernate.Transaction;
import util.HibernateUtil;
import org.hibernate.Session;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //SOY MODELO B
    //Mi bbdd --> tienda_tech_m21_b
    Pedido p1 = new Pedido("marialobodam@gmail.com",LocalDate.of(2026, 02, 19), "CREADO");

    Session session = HibernateUtil.getSessionFactory().openSession();


    Transaction tx = session.beginTransaction();
    session.persist(p1);

    tx.commit();

    System.out.println("Pedido: "+p1.toString());
    session.close();
    HibernateUtil.shutdown();
}
