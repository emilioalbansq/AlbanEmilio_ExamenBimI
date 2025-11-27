package aeANTDRON2K25.aeHormigas;

import aeANTDRON2K25.aeAlimento.aeAlimento;
import aeANTDRON2K25.aeAlimento.aeOmnivoro;

public class aeHZangano extends aeHormiga implements aeIHormiga{

    public aeHZangano(){

    }


    @Override
    public boolean aeComer(aeAlimento aeComida) {
        if (((aeOmnivoro) aeComida).aeToString().equalsIgnoreCase("Plantas")){
            System.out.println("La Hormiga de tipo Zángano VIVE.");
            return true;
        } else {
            System.out.println("La Hormiga de tipo Zángano MUERE.");
            return false;
        }

    }

}
