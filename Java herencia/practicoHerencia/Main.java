import Entidades.ClientePremium;
import Entidades.PersonaFisica;
import Entidades.PersonaJuridica;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public static void main(String[] args) {
    PersonaFisica cliente1 = new PersonaFisica(1, 11111111, "Mateo", "Ciotti", "Mi casa 123", "Mateociotti@gmail.com", LocalDate.now(), 46583549, 300000, LocalDate.of(2004, 04, 25), "Programador");
    PersonaJuridica cliente2 = new PersonaJuridica(1, 11111111, "Ciotec", "", "Mi casa 123", "Mateociotti@gmail.com", LocalDate.now(), "xxxxxxx", "Inmobiliario", "Marcelo Gallardo", 4000000);
    ClientePremium cliente3 = new ClientePremium(1, 11111111, "Mateo", "Ciotti", "Mi casa 123", "Mateociotti@gmail.com", LocalDate.now(), 80000000,"Mateo Ciotti");

    System.out.println(cliente1.toString());
    System.out.println(cliente2.toString());
    System.out.println(cliente3.toString());
}