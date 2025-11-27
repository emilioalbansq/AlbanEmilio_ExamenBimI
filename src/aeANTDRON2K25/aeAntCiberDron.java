package aeANTDRON2K25;

public class aeAntCiberDron implements aeIIA{

    public aeBBA aeBomba = new aeBBA(); 

    public aeAntCiberDron(){}

    @Override
    public boolean aeBuscar (String aeTipoArsenal) {
        
        //Automata
        int aeEstado = 0; // q0

        for (int i = 0; i < aeTipoArsenal.length(); i++) {
            char c = aeTipoArsenal.charAt(i);
            switch (aeEstado) {
                case 0:
                    if (c == 'a') aeEstado = 1;
                    else return false;
                    break;
                case 1:
                    if (c == 'b') aeEstado = 2;
                    else return false;
                    break;
                case 2:
                    if (c == 'c') {
                        aeEstado = 3;
                        aeBomba.aeExplotar(aeTipoArsenal);
                    }
                    else return false;
                    break;
                case 3:
                    // ya en q3, cualquier símbolo extra invalida la cadena
                    return false;
                default:
                    return false;
            }
        }
        // Acepta si se terminó en q3
        return aeEstado == 3;
    }
    
    

}
