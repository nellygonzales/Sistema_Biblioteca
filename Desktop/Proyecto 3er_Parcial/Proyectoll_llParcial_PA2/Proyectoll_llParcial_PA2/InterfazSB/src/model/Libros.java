/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Objects;

/**
 *
 * @author Client
 */
public class Libros {
    
    private int id_libro;
    private String titulo;
    private String isbn;
    private int ano_publicacion;
    private int id_categoria;
    
    public Libros(){
        
    }
   

    public int getId_libro() {
        return id_libro;
    }

    public void setId_libro(int id_libro) {
        this.id_libro = id_libro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getAno_publicacion() {
        return ano_publicacion;
    }

    public void setAno_publicacion(int ano_publicacion) {
        this.ano_publicacion = ano_publicacion;
    }

    public int getId_categoria() {
        return id_categoria;
    }

    public void setId_categoria(int id_categoria) {
        this.id_categoria = id_categoria;
    }

    public Libros(int id_libro, String titulo, String isbn, int ano_publicacion, int id_categoria) {
        this.id_libro = id_libro;
        this.titulo = titulo;
        this.isbn = isbn;
        this.ano_publicacion = ano_publicacion;
        this.id_categoria = id_categoria;
    }
    

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 11 * hash + this.id_libro;
        hash = 11 * hash + Objects.hashCode(this.titulo);
        hash = 11 * hash + Objects.hashCode(this.isbn);
        hash = 11 * hash + this.ano_publicacion;
        hash = 11 * hash + this.id_categoria;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Libros other = (Libros) obj;
        if (this.id_libro != other.id_libro) {
            return false;
        }
        if (this.ano_publicacion != other.ano_publicacion) {
            return false;
        }
        if (this.id_categoria != other.id_categoria) {
            return false;
        }
        if (!Objects.equals(this.titulo, other.titulo)) {
            return false;
        }
        return Objects.equals(this.isbn, other.isbn);
    }
    
    
}

