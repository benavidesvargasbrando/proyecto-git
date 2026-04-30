package pe.unas.demoapi6.presentation;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class InicioController {

    @GetMapping("/")
    public Map<String, String> inicio() {
        return Map.of(
                "mensaje", "API DemoAPI6 funcionando correctamente",
                "productos", "http://localhost:8080/productos",
                "total", "http://localhost:8080/productos/total"
        );
    }
}