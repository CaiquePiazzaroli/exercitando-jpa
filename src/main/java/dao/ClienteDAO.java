package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import model.Cliente;

import java.util.List;

public class ClienteDAO {

    private EntityManager em;

    public ClienteDAO(EntityManager em) {
        this.em = em;
    }

    public Cliente criar (Cliente cliente) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(cliente);
        tx.commit();
        return cliente;
    }

    public Cliente buscarPorId(Long id) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Cliente cli = em.find(Cliente.class, id);
        tx.commit();
        return cli;
    }

    public List<Cliente> buscarTodos() {
        return em.createQuery("FROM Cliente", Cliente.class).getResultList();
    }

    public Cliente atualizar(Cliente cliente) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Cliente clienteAtualizado = em.merge(cliente);
        tx.commit();
        return clienteAtualizado;
    }

    public void remover(Long id) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Cliente cli = em.find(Cliente.class, id);
        if(cli != null) {
            em.remove(cli);
        }
        tx.commit();
    }


}
