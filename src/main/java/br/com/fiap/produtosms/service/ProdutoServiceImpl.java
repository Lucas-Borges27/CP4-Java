package br.com.fiap.produtosms.service;

import br.com.fiap.produtosms.entities.Produto;
import br.com.fiap.produtosms.repositories.ProdutoRepository;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoRepository repository;
    private final EntityManager entityManager;

    public ProdutoServiceImpl(ProdutoRepository repository, EntityManager entityManager) {
        this.repository = repository;
        this.entityManager = entityManager;
    }

    @Override
    public Produto findById(UUID codigo) {
        return this.repository.findById(codigo)
                .orElseThrow(() -> new NoSuchElementException("Produto nao encontrado"));
    }

    @Override
    public List<Produto> findAll() {
        return this.repository.findAll();
    }

    @Override
    @Transactional
    public void saveOrUpdate(Produto produto) {
        var produtoExistente = this.repository.findById(produto.getCodigo());
        if (produtoExistente.isPresent()) {
            var entity = produtoExistente.get();
            entity.setNome(produto.getNome());
            entity.setDescricao(produto.getDescricao());
            entity.setPreco(produto.getPreco());
            entity.setCategoria(produto.getCategoria());
            return;
        }

        this.entityManager.persist(produto);
    }

    @Override
    @Transactional
    public void deleteById(UUID codigo) {
        this.repository.deleteById(codigo);
    }
}
