package com.mx.ApiRestCelulares.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestCelulares.model.Marcas;
import com.mx.ApiRestCelulares.service.MarcaSrvImp;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping(path="api/version2")
@CrossOrigin

public class MarcasWs {
	@Autowired
	MarcaSrvImp marcaSrvImp;
	
	//http://localhost:9000/api/version2/mostrar
	@GetMapping(path="mostrar")
	public List<Marcas> mostrar(){
		return marcaSrvImp.mostrar();
		
	}

    //http://localhost:9000/api/version2/guardar
	// Guardar marca
    @PostMapping(path = "guardar")
    public String guardar(@RequestBody Marcas marca) {
        return marcaSrvImp.guardarMarca(marca);
    }

   // http://localhost:9000/api/version2/eliminar?idMarca=1
    // Eliminar marca
    @DeleteMapping(path = "eliminar")
    public String eliminar(@RequestParam(name = "idMarca") Integer idMarca) {
        return marcaSrvImp.eliminarMarca(idMarca);
    }
}


