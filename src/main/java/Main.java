import dao.ClienteDAO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Cliente;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("exercitando-jpa");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        ClienteDAO clienteDao = new ClienteDAO(entityManager);

        // Salvando um cliente
        Cliente cli = new Cliente();
        cli.setNome("Teodoro da Silva");
        clienteDao.criar(cli);

        // Buscando um cliente por ID
        Cliente clienteBanco = clienteDao.buscarPorId(1L);
        System.out.println(clienteBanco.getNome());

        // Buscando todos os clientes
        List<Cliente> listaDeClientes = clienteDao.buscarTodos();
        System.out.println(listaDeClientes);

        // Atualizando um cliente
        Cliente cliAtualizado = new Cliente();
        cliAtualizado.setId(4L);
        cliAtualizado.setNome("Teodoro da Silva Gomes Almeida");
        clienteDao.atualizar(cliAtualizado);

        // Removendo um cliente
        clienteDao.remover(2L);

        entityManager.close();
        entityManagerFactory.close();
    }
}
