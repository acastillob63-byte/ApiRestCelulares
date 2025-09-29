package com.mx.ApiRestCelulares.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;


/*
CREATE TABLE MODELOS(
ID_MODELO INT PRIMARY KEY,
NOMBRE VARCHAR2(80) NOT NULL,
PRECIO FLOAT NOT NULL,
STOCK INT NOT NULL,
ID_MARCA INT NOT NULL,
FOREIGN KEY (ID_MARCA) REFERENCES MARCA(ID_MARCA)
);*/


@Entity
@Table (name = "Modelos")
@Data
public class Modelos {

	@Id
	@Column(name="ID_MODELO",columnDefinition ="INTEGER",nullable = false)
	private Integer idModelo;
	
	@Column(name="NOMBRE",columnDefinition ="STRING",nullable = false)
	private String nombre;
	
	@Column(name="PRECIO",columnDefinition ="FLOAT",nullable = false)
	private float precio;
	
	@Column(name="STOCK",columnDefinition ="INTEGER",nullable = false)
	private Integer stock;
	
	//cardinalidad
	//muchos modelos perntece a una marca
	
	
	//fetch = FetchType.EAGER sirve para indicar que la relacion va ser cargada 
	//al momento
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="ID_MARCA")
	private Marcas marca; // estas variable de tipo objeto debe ser igual a lo que se puso en el mappedBy
	
}
	
	
	
	
	
	
