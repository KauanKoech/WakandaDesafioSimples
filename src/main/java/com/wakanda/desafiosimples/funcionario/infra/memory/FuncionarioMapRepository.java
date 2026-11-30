package com.wakanda.desafiosimples.funcionario.infra.memory;

import com.wakanda.desafiosimples.funcionario.application.FuncionarioRepository;
import com.wakanda.desafiosimples.funcionario.domain.Funcionario;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class FuncionarioMapRepository implements FuncionarioRepository {

    private final ConcurrentHashMap<Long, Funcionario> banco = new ConcurrentHashMap<>();
    private final AtomicLong geradorId = new AtomicLong(1);


    @Override
    public Funcionario save(Funcionario funcionario) {
        if(funcionario.getId() == null) {
            Long novoId = geradorId.getAndIncrement();
            Funcionario comId = funcionario.withId(novoId);
            banco.put(novoId, comId);
            return comId;
        }
        if(!banco.containsKey(funcionario.getId())){
            throw new IllegalArgumentException("Funcionário não encontrado para atualização");
        }
        banco.put(funcionario.getId(), funcionario);
        return funcionario;
    }

    @Override
    public Optional<Funcionario> findById(Long id) {
        return Optional.ofNullable(banco.get(id));
    }

    @Override
    public List<Funcionario> findAll() {
        return new ArrayList<>(banco.values());
    }

    @Override
    public void deleteById(Long id) {
        banco.remove(id);
    }
}
