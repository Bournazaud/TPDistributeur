package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}
    @Test
    // S3 : n'imprime pas si pas asser d'argent
    void nImprimePasSiPasAsserDargent(){
        // GIVEN un distributeur vierge
        // WHEN : je n'insere pas asser d'argent
        machine.insertMoney(PRICE-1);
        // THEN : Je ne peux pas imprimer un ticket
        assertFalse(machine.printTicket(),"Pas asser d'argent pour vous sortir un tiket");
    }

    @Test
    // S4 : imprime si le montant est suffisant
    void ImprimeTiketSiMontantSuffisant(){
        // GIVEN un distributeur vierge
        // WHEN : j'insère la bonne somme
        machine.insertMoney(PRICE);
        // THEN : Je peux imprimer un ticket
        assertTrue(machine.printTicket(),"Le ticket est imprimer");

    }

    @Test
    //S5 : le prix du ticket est décrémenté
    void DécrementationDuPrixTicket(){
        // GIVEN: un distributeur vierge
        // WHEN : J'imprime un tiket
        machine.insertMoney(PRICE);
        machine.printTicket();
        // THEN : Le prix du ticket est décrémenté
        assertEquals(0,machine.getBalance(),"Le prix du ticket est décrémenté");


    }

    @Test
    //S6 : le montant collecté est mis à jour
    void MontantCollecteMisAJour(){
        // GIVEN: machine vierge
        // WHEN: J'imprime un ticket
        machine.insertMoney(PRICE);
        machine.printTicket();
        // THEN: Le montant collecté est mis à jour
        assertEquals(PRICE,machine.getTotal(),"Le montant collecté est mis à jour");


    }
    @Test
    // S7: Rend correctement la monaie
    void refundRendArgent(){
        // GIVEN: Machine vierge
        // WHEN: Retour de monaie
        machine.insertMoney(PRICE);
        // THEN: La Monaie est rendue
        assertEquals(PRICE,machine.refund(),"Voici votre monaie");
    }

    @Test
    // S8: Remet la balance a 0
    void refundRemetLaBalanceA0(){
        // GIVEN: Machine vierge
        // WHEN: Retour de monaie
        machine.insertMoney(PRICE);
        machine.refund();
        // THEN: La balance est remise à 0
        assertEquals(0,machine.getBalance(),"La balance est remise à 0");
    }

    @Test
    // S9: On ne peut pas inserer un montant négatif
    void MontantNegatif(){
        // GIVEN: Machine vierge
        // WHEN: On insère un montant négatif
        machine.insertMoney(-10);
        // THEN: L'exception est levée
        assertEquals(0,machine.getBalance(),"Vous ne pouvez pas inserer un montant négatif");

    }

    @Test
    // S10 On ne peut pas creer une machine qui delivre des tickets de prix négatif
    void MachineTicketNegatif(){
        //GIVEN: Pas de machine creer
        // On insère un prix négatif
        assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-10));
    }



}
