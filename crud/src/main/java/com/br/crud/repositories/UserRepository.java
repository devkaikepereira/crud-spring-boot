package com.br.crud.repositories;

import com.br.crud.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    /* Interface Repository serve para intermediar a comunicação entre o seu sistema e o banco de dados.
    Atua como uma "ponte", permitindo que você salve, busque, altere ou delete dados sem precisar
    escrever consultas SQL complexas diretamente no meio da sua regra de negócio. */

    /* não é necessário criar a implementação da interface, pois o Spring Data JPA
    já tem uma implementação padrão para a interface que extende JpaRepository<User, Long> */
}
