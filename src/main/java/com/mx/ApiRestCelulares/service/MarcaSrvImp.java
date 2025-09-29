package com.mx.ApiRestCelulares.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestCelulares.dao.MarcasDao;
import com.mx.ApiRestCelulares.model.Marcas;

@Service
public class MarcaSrvImp {

	
	@Autowired
	
	MarcasDao marcasDao;
	
	
	@Transactional(readOnly = true)
	public List<Marcas>mostrar(){
		//casteo ---Polimorfismo puro ---cambiar untipo de dato por otro
		return (List<Marcas>) marcasDao.findAll();
	}
	
	// Guardar una nueva marca con validaciones
    @Transactional
    public String guardarMarca(Marcas marca) {
        String bandera = "ok";

        for (Marcas c : marcasDao.findAll()) {
            if (c.getIdMarca().equals(marca.getIdMarca()) && c.getNombre().equalsIgnoreCase(marca.getNombre())) {
                bandera = "Ya existe una marca con ese ID y nombre.";
                break;
            } else if (c.getIdMarca().equals(marca.getIdMarca())) {
                bandera = "Ya existe una marca con ese ID.";
                break;
            } else if (c.getNombre().equalsIgnoreCase(marca.getNombre())) {
                bandera = "Ya existe una marca con ese nombre.";
                break;
            }
        }
        if (bandera.equals("ok")) {
            marcasDao.save(marca);
            bandera = "Marca guardada exitosamente.";
        }

        return bandera;
    }

    // Eliminar marca con protección
    @Transactional
    public String eliminarMarca(Integer idMarca) {
        if (marcasDao.existsById(idMarca)) {
            return "Este ID está protegido. No se puede eliminar.";
        } else {
            return "No se encontró ninguna marca con ese ID.";
        }
    }
}