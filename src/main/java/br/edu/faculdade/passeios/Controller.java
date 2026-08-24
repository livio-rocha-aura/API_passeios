package br.edu.faculdade.passeios;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController

public class Controller {

    passeio passeio1 = new passeio("coqueirinho","Litoral sul", 240, 150);
    passeio passeio2 = new passeio("Farol do Cabo Branco","João Pessoa - Praias", 120, 60);
    passeio passeio3 = new passeio("Por do sol do Jacaré","Cabedelo - Praias", 120, 80);

    @GetMapping("/boas-vindas")
    public String boasVindas(){
        return "API de passeios turísticos em João Pessoa e região";
    }

    @GetMapping("/destaque")
    public passeio destaque(){
        return passeio3;
    }

    @GetMapping("/passeios")
    public List<passeio> passeios(){
        return  List.of(passeio1, passeio2, passeio3);
    }

}
