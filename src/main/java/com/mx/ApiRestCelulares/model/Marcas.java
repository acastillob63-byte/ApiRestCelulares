package com.mx.ApiRestCelulares.model;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.apache.el.parser.AstFalse;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;


//mapear la tabla
/*CREATE TABLE MARCA(
ID_MARCA INT PRIMARY KEY,
NOMBRE VARCHAR2(80) NOT NULL,
ORIGEN VARCHAR2(80)
);*/



//estereotipos o anotaciones --- para aceder a la funcionalidad de las dependencias 
//spring data

@Entity 
@Table(name="Marca")
@Data


public class Marcas {
	
	
	//LOS CAMPOS DE LA TABLA
	@Id
	@Column(name="ID_MARCA",columnDefinition = "INTEGER", nullable = false)
     private Integer idMarca;
	
	
	@Column(name="NOMBRE",columnDefinition = "STRING",nullable = false)
	private String Nombre;
	
	@Column(name="ORIGEN",columnDefinition ="STRING",nullable = false)
	private String Origen;
	
	//CARDINALIDAD O RELACION ENTRE LAS CLASES 
	// UNA MARCA TIENE MUCHOS MODELOS
	
	@OneToMany(mappedBy = "marca", cascade =CascadeType.ALL)
	@JsonIgnore // para ignorar una proiedad
	private List<Modelos> lista = new ArrayList<>();
	
	

}
