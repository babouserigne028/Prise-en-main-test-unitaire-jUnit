package net.esmtaql;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FactorielleTest {

    @Test
    protected void factorialTest(){
         Factorielle  fact = new Factorielle();
        int résultatObtenu = fact.factorielle(3);
        assertEquals(7, résultatObtenu);


    }

}