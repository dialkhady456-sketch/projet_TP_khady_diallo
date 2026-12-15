package sn.isep.billetterie;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;

import org.junit.jupiter.api.Test;

class ConversionTest {

    private final Conversion conversion = new Conversion();

    @Test
    void zero_franc_vaut_zero_euro() {
        assertThat(conversion.enEuros(0)).isZero();
    }

    @Test
    void six_cent_cinquante_cinq_mille_neuf_cent_cinquante_sept_francs_valent_mille_euros() {
        assertThat(conversion.enEuros(655957)).isEqualTo(1000.0);
    }

    @Test
    void mille_francs_valent_environ_1_5245_euro() {
        assertThat(conversion.enEuros(1000)).isCloseTo(1.5245, within(0.0001));
    }

    @Test
    void un_montant_negatif_est_refuse() {
        assertThatThrownBy(() -> conversion.enEuros(-1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Montant negatif");
    }
}
