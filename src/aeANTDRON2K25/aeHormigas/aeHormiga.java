package aeANTDRON2K25.aeHormigas;

import aeANTDRON2K25.aeAntCiberDron;

public abstract class aeHormiga {

    public aeAntCiberDron AntCiberDron = new aeAntCiberDron();

    public aeHormiga (){

    }

    

    public boolean aeBuscar(String aeTipoArsenal){ //Refactorizacion
        aeAntCiberDron aeAntCiberDron = new aeAntCiberDron();
        aeAntCiberDron.aeBuscar(aeTipoArsenal);
        return true;
    }

}
