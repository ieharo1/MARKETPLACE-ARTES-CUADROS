package com.example.practicanro07.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "obra")
public class Obra {
    @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String titulo;
private String descripcion;
private BigDecimal precio;
private Long artistaId;
private Long categoriaId;
private String imagenUrl;

    public Long getId() { return id; }
public void setId(Long id) { this.id = id; }

public String getTitulo() { return titulo; }
public void setTitulo(String titulo) { this.titulo = titulo; }

public String getDescripcion() { return descripcion; }
public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

public BigDecimal getPrecio() { return precio; }
public void setPrecio(BigDecimal precio) { this.precio = precio; }

public Long getArtistaId() { return artistaId; }
public void setArtistaId(Long artistaId) { this.artistaId = artistaId; }

public Long getCategoriaId() { return categoriaId; }
public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }

public String getImagenUrl() { return imagenUrl; }
public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }
}
