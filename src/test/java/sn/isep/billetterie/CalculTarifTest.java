package sn.isep.billetterie;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class CalculTarifTest {

    private final CalculTarif calcul = new CalculTarif();

    @ParameterizedTest(name = "zone {0}, {1} ans, etudiant={2} : {3} FCFA")
    @CsvSource({
            "1, 30, false, 200", // Detects an incorrect zone 1 full fare.
            "2, 30, false, 400", // Detects an incorrect zone 2 full fare.
            "1, 5, false, 200", // Detects making age 5 free.
            "1, 4, false, 0", // Detects charging a child aged 4.
            "2, 0, false, 0", // Detects rejecting age zero as negative.
            "2, 59, false, 400", // Detects applying the senior discount at age 59.
            "2, 20, true, 300", // Detects changing the student discount from 25%.
            "2, 60, true, 200" // Detects age 60 and applying the weaker discount to a student senior.
    })
    void le_prix_correspond_a_la_zone_a_l_age_et_au_statut_etudiant(
            int zone, int age, boolean etudiant, int prixAttendu) {
        assertThat(calcul.prix(zone, age, etudiant)).isEqualTo(prixAttendu);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 4, -1})
    void une_zone_inconnue_est_refusee(int zone) {
        assertThatThrownBy(() -> calcul.prix(zone, 30, false))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Zone inconnue : " + zone);
    }

    @Test
    void un_age_negatif_est_refuse_avec_le_message_attendu() {
        assertThatThrownBy(() -> calcul.prix(1, -1, false))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Age negatif : -1");
    }
}
