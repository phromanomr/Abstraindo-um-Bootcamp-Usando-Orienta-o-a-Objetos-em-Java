import br.com.dio.desafio.dominio.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main() {
        var dev = new Dev("Phelipe");
        var bootcamp = new Bootcamp("Bootcamp Java", "Bootcamp Java do 0 ao absoluto", LocalDate.of(2026, 2, 1), LocalDate.of(2026, 2, 28));

        var cursoJava = new Curso("Curso java", "Curso de 80h de introdução ao java", 80);
        var cursoPython = new Curso("Curso de python", "Curso de python avançado, carga horária de 120h", 120);
        var mentoriaC = new Mentoria("Mentoria de C", "Mentoria com o doutor Carlos Rocha sobre os fundamentos de C no dia 05/02/2026", LocalDate.of(2026, 2, 5));

        bootcamp.getConteudos().add(cursoJava);
        bootcamp.getDevs().add(dev);

        System.out.println(bootcamp);

        dev.inscrever(cursoJava);
        dev.inscrever(cursoPython);
        dev.inscrever(mentoriaC);

        dev.concluir(cursoJava);

        System.out.println(bootcamp);
    }
}
