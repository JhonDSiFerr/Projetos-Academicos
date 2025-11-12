package PatterFactory;

import Model.Orcamento;

import java.math.BigDecimal;

public class IcmsMG implements CalculoPorRegiao {
    @Override
    public BigDecimal CalculoPorRegiao(Orcamento orcamento) {
        return Orcamento.valorOrcamento.multiply(new BigDecimal("0.18"));
    }
}
