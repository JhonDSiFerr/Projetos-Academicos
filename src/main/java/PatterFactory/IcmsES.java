package PatterFactory;

import Model.Orcamento;

import java.math.BigDecimal;

public class IcmsES implements CalculoPorRegiao {
    @Override
    public BigDecimal CalculoPorRegiao(Orcamento orcamento) {
        return Orcamento.valorOrcamento.multiply(new BigDecimal("0.17"));
    }
}
