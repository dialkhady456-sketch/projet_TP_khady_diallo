package sn.isep.billetterie;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ListeStatiqueTest {

    private static final List<Integer> prixAjoutes = new ArrayList<>();

    @BeforeEach
    void viderLaListe() {
        prixAjoutes.clear();
    }

    @Test
    void le_premier_test_ajoute_un_prix_dans_la_liste() {
        prixAjoutes.add(200);
        assertThat(prixAjoutes).hasSize(1);
    }

    @Test
    void le_second_test_ajoute_un_prix_dans_la_liste() {
        prixAjoutes.add(400);
        assertThat(prixAjoutes).hasSize(1);
    }
}
