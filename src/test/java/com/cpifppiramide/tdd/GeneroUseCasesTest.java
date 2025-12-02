package com.cpifppiramide.tdd;

import com.cpifppiramide.tdd.generos.application.GeneroUseCases;
import com.cpifppiramide.tdd.generos.domain.Genero;
import com.cpifppiramide.tdd.generos.infrastructure.db.GeneroRepositoryMySQL;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class GeneroUseCasesTest {

    private GeneroUseCases generoUseCases;

    public GeneroUseCasesTest() {
        this.generoUseCases = new GeneroUseCases(new GeneroRepositoryMySQL());
    }

    @Test
    void saveAndList(){
        Genero genero = new Genero("Acción");
        this.generoUseCases.save(genero);
        List<Genero> generoList = this.generoUseCases.list();
        Boolean existe = generoList.contains(genero);
        assertEquals(true, existe);
    }

    @AfterEach
    void reset(){
        this.generoUseCases.reset();
    }

}
