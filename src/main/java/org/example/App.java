package org.example;

import Model.Orcamento;
import PatterFactory.IcmsFactory;

import java.math.BigDecimal;

public class App {
   public static void main( String[] publicargs ) {
         Orcamento orcamento = new Orcamento(new BigDecimal("1000.00"),"Icms_Mg");
         IcmsFactory icmsFactory = new IcmsFactory();
         BigDecimal resultado = icmsFactory.getIcmsPorEstado("Icms_MG").CalculoPorRegiao(orcamento);
         System.out.println(resultado);
     }
    }
