package Model;

import java.math.BigDecimal;

public class Orcamento {
    public static BigDecimal valorOrcamento;

    public String icmsRegiao;

    public Orcamento(BigDecimal valorOrcamento, String icmsRegiao) {
        this.valorOrcamento = valorOrcamento;
        this.icmsRegiao = icmsRegiao;
    }
}
