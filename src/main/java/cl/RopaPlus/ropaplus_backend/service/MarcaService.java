package cl.RopaPlus.ropaplus_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.RopaPlus.ropaplus_backend.model.Marca;
import cl.RopaPlus.ropaplus_backend.repository.MarcaRepository;
import cl.RopaPlus.ropaplus_backend.util.Util;

@Service
public class MarcaService {
    @Autowired
    private MarcaRepository marcaRepository;

    public void almacenarMarca(Marca marca){

        Util util= new Util();

        marca.setIdMarca(util.generarID());

        marcaRepository.save(marca);
    }

}
