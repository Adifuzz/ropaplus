package cl.RopaPlus.ropaplus_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.RopaPlus.ropaplus_backend.model.Marca;
import cl.RopaPlus.ropaplus_backend.service.MarcaService;

@RestController
@RequestMapping("/Marca")
public class MarcaController {
    @Autowired
    private MarcaService marcaService;

    @PostMapping
    public void malmacenarMarca(@RequestBody Marca marca){
        marcaService.almacenarMarca(marca);
    }

}
