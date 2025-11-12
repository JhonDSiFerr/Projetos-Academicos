package PatterFactory;

public class IcmsFactory {
    public CalculoPorRegiao getIcmsPorEstado(String nomeEstado){
        if (nomeEstado.equalsIgnoreCase("Icms_MG")){
            return new IcmsMG();
        } else if (nomeEstado.equalsIgnoreCase("Icms_SP")) {
            return new IcmsSP();
        } else if (nomeEstado.equalsIgnoreCase("Icms_RJ")) {
            return new IcmsRJ();
        } else if (nomeEstado.equalsIgnoreCase("Icms_ES")) {
         return new IcmsES();
        }else {
            System.out.println("Valor Invalido - Icms Não Cadastrado");
            return null;
        }
    }
}
