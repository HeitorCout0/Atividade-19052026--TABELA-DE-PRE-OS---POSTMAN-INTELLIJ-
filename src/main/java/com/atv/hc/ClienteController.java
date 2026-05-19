package com.atv.hc;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @GetMapping
    public ClienteResponse getCliente() {
        return new ClienteResponse(
                "Eliel",
                List.of(
                        new ProdutoDTO(1L, "Mouse", 120.0),
                        new ProdutoDTO(2L, "Teclado", 250.0)
                )
        );
    }
}