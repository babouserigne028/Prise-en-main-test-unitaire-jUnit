package net.esmtaql;

import org.junit.jupiter.api.*;
import java.time.Duration;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class CalculatriceTest {

    private Calculatrice calculatrice;
    private static Instant debutSession;

    @BeforeAll
    static void setupAll() {
        debutSession = Instant.now();
    }

    @BeforeEach
    void setUp() {
        calculatrice = new Calculatrice();
    }

    @AfterEach
    void tearDown() {
        calculatrice = null;
    }

    @AfterAll
    static void tearDownAll() {
        Instant finSession = Instant.now();
        long dureeMs = Duration.between(debutSession, finSession).toMillis();
        System.out.println("Temps de traitement total : " + dureeMs + " ms");
    }

    @Test
    public void additionTest(){
        int résultatObtenu = calculatrice.add(10, 20);
        assertEquals(30, résultatObtenu);
    }

    @Test
    public void soustractionTest(){
        int résultatObtenu = calculatrice.soustraire(20, 20);
        assertEquals(0, résultatObtenu);
    }

    @Test
    public void multiplierTest(){
        int résultatObtenu = calculatrice.multiplier(2, 1);
        assertEquals(2, résultatObtenu);
    }

    @Test
    public void diviserTest(){
        int résultatObtenu = calculatrice.diviser(2, 1);
        assertEquals(2, résultatObtenu);
    }
}
