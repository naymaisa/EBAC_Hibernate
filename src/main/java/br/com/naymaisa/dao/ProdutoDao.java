/**
 * @author nayara.maisa
 */

package br.com.naymaisa.dao;

import br.com.naymaisa.domain.Produto;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;

public class ProdutoDao implements IProdutoDao {

    private EntityManagerFactory emf;

    public ProdutoDao() {
        this.emf = Persistence.createEntityManagerFactory("ExemploJPA");
    }

    @Override
    public Produto cadastrar(Produto produto) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(produto);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
        return produto;
    }

    @Override
    public Produto buscarPorCodigo(String codigo) {
        EntityManager em = emf.createEntityManager();
        try {
            List<Produto> resultados = em.createQuery(
                            "SELECT p FROM Produto p WHERE p.codigo = :codigo", Produto.class)
                    .setParameter("codigo", codigo)
                    .getResultList();
            return resultados.isEmpty() ? null : resultados.get(0);
        } finally {
            em.close();
        }
    }

    @Override
    public Produto alterar(Produto produto) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            produto = em.merge(produto);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
        return produto;
    }

    @Override
    public void excluir(Produto produto) {
        if (produto == null) return;
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Produto managed = em.merge(produto);
            em.remove(managed);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}