package com.example.Examen1Back2.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "cursos") // Se añade la anotación @Table para definir el nombre de la tabla.
public class Curso {

    // Se corrige la anotación @I por @Id.
    @Id
    // Se corrige @Ge por @GeneratedValue y se completa la estrategia de generación.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Se añade la anotación @Column para el nombre de la columna.
    @Column(name = "id_curso")
    private Integer id;

    // Se añade el punto y coma (;) que faltaba y se añade la anotación @Column.
    @Column(length = 200)
    private String nombre;

    @ManyToOne
    // Se corrige la referencia en @JoinColumn. Debe apuntar al ID de la tabla `docentes`.
    @JoinColumn(name="fk_docente", referencedColumnName = "id_docente")
    @JsonBackReference(value = "docente-curso")
    // Se añade el punto y coma (;) que faltaba.
    private Docente docente;

    // Se agrega el constructor por defecto y el constructor con todos los campos.
    public Curso() {
    }

    public Curso(Integer id, String nombre, Docente docente) {
        this.id = id;
        this.nombre = nombre;
        this.docente = docente;
    }

    // Se agregan todos los getters y setters para cumplir con los requisitos.

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Docente getDocente() {
        return docente;
    }

    public void setDocente(Docente docente) {
        this.docente = docente;
    }
}
