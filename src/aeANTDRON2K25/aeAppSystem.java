package aeANTDRON2K25;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import aeANTDRON2K25.aeAlimento.aeOmnivoro;
import aeANTDRON2K25.aeHormigas.aeHZangano;

public class aeAppSystem {

    public aeAppSystem(){

    }

    
    
    public void aeInicializar() throws InterruptedException{
        
        aeHZangano aehormzan = new aeHZangano();
        aeOmnivoro aePlanta = new aeOmnivoro();
        String nombre = "Albán Emilio";
        String cedula = "1751257088";

        // Mostrar datos iniciales
        System.out.println(" ");
        System.out.println("[+] INFORMACIÓN:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Cédula: " + cedula);
        System.out.println();
        System.out.println("[+] COORDENADAS UCRANIANAS:");
        System.out.println("  Loading ");

        //Leer archivo CSV
        try (BufferedReader br = new BufferedReader(new FileReader("aeEstrategiaGuerra/AlbanEmilio.csv"))) {
            String line;
            
            while ((line = br.readLine()) != null) {
                System.out.println(loading() + line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("[+] VIDA DE LA HORMIGA GUERRERA RUSA:");
        aehormzan.aeComer(aePlanta);

        System.out.println("[+] COORDENADAS UCRANIANAS A DESTRUIR:");
        aehormzan.aeBuscar("abc");
        aehormzan.aeBuscar("abc");

    }

    public char loading() throws InterruptedException{ //REFACTORIZACION metodo para el loading
        String[] simbolo = {"o0o", "oo0", "o0o", "0oo"};

        int pos = 0;
        for(int i = 0; i <= 100; i++){
            System.out.print("\r " + simbolo[pos] + " " + i + " %");
            Thread.sleep(100);
            
            if (pos == 3) pos = 0;
            else pos++;
        }
        return ' ';
    }

}
