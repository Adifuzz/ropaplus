package cl.RopaPlus.ropaplus_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.RopaPlus.ropaplus_backend.model.Marca;

public interface MarcaRepository extends JpaRepository<Marca,String>{
    public Marca findByNombreMarca(String nombreMarca);
}
