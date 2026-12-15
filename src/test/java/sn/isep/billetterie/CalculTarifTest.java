package sn.isep.billetterie;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CalculTarifTest {

    private final CalculTarif calcul = new CalculTarif();

    @Test
    void un_adulte_en_zone_1_paie_200_francs() {
        int prix = calcul.prix(1, 30, false);
        assertThat(prix).isEqualTo(200);
    }

    @Test
    void un_adulte_de_30_ans_en_zone_3_paie_600_francs() {
        int prix = calcul.prix(3, 30, false);
        assertThat(prix).isEqualTo(600);
    }

    @Test
    void un_senior_de_70_ans_en_zone_2_paie_200_francs() {
        int prix = calcul.prix(2, 70, false);
        assertThat(prix).isEqualTo(200);
    }

    @Test
    void un_etudiant_senior_de_60_ans_en_zone_2_paie_200_francs() {
        int prix = calcul.prix(2, 60, true);
        assertThat(prix).isEqualTo(200);
    }

    @Test
    void un_etudiant_de_20_ans_en_zone_2_paie_300_francs() {
        int prix = calcul.prix(2, 20, true);
        assertThat(prix).isEqualTo(300);
    }

    @Test
    void un_senior_de_70_ans_en_zone_3_paie_300_francs() {
        int prix = calcul.prix(3, 70, false);
        assertThat(prix).isEqualTo(300);
    }

    @Test
    void une_personne_de_5_ans_en_zone_1_paie_200_francs() {
        int prix = calcul.prix(1, 5, false);
        assertThat(prix).isEqualTo(200);
    }

    @Test
    void un_enfant_de_4_ans_en_zone_1_voyage_gratuitement() {
        int prix = calcul.prix(1, 4, false);
        assertThat(prix).isZero();
    }

    @Test
    void un_adulte_de_30_ans_en_zone_2_paie_400_francs() {
        int prix = calcul.prix(2, 30, false);
        assertThat(prix).isEqualTo(400);
    }

    @Test
    void un_etudiant_de_20_ans_en_zone_3_paie_450_francs() {
        int prix = calcul.prix(3, 20, true);
        assertThat(prix).isEqualTo(450);
    }

    @Test
    void une_personne_de_59_ans_en_zone_2_paie_400_francs() {
        int prix = calcul.prix(2, 59, false);
        assertThat(prix).isEqualTo(400);
    }

}
