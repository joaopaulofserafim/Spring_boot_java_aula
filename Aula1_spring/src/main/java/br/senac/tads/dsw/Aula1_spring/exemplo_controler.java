package br.senac.tads.dsw.Aula1_spring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class exemplo_controler {

    @GetMapping
    public String gerarJson(){
        exemplo e = new exemplo(1, "João", "joao@teste.com");
        String json = """
        {
           "id": %d,
           "nome": "%s",
           "email": "%s"
        }
         """
        .formatted(e.getId(), e.getNome(), e.getEmail());
        return json;    
    }

    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    
    @GetMapping("/v2")
    public exemplo gerarJson2(){
       return new exemplo(2, "Maria", "maria@teste.com");
    }

}
