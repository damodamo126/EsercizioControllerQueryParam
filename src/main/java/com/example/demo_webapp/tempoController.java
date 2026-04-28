package com.example.demo_webapp;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1")
public class tempoController {

    @RequestMapping(method= RequestMethod.GET, path="/ciao")
    @GetMapping(path="/ciao")
    public String greet(@RequestParam (required = true) String nome,
                        @RequestParam (required = true)String provincia) {
        return "Ciao " + nome + ", com'è il tempo in " + provincia + "?";
    }
}
