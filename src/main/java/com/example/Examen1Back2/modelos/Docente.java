package com.example.Examen1Back2.modelos;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

// Se corrige la anotación @Entit por @Entity.
// También se añade la anotación @Table para especificar el nombre de la tabla.
@Entity
@Table(name = "docentes")
public class Docente {

    // Se agrega la anotación @Id, que faltaba, y se corrige la anotación @Column.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_docente")
    private Integer id;

    // Se añade la anotación @Column para establecer la longitud de la especialidad.
    @Column(length = 200)
    private String especialidad;

    @OneToMany(mappedBy = "docente")
    @JsonManagedReference(value = "docente-curso")
    private List<Curso> cursos;

    // Se añade la anotación @Column para el nombre de la columna.
    // La anotación @OneToOne y @JoinColumn ya están bien configuradas.
    @OneToOne
    @JoinColumn(name = "fk_usuario", referencedColumnName = "id_usuario")
    @JsonManagedReference(value = "docente-usuario")
    private Usuario usuario;

    // Se añade el constructor por defecto, que es necesario para JPA.
    public Docente() {
    }

    // Se añade un constructor con todos los campos.
    public Docente(Integer id, String especialidad, List<Curso> cursos, Usuario usuario) {
        this.id = id;
        this.especialidad = especialidad;
        this.cursos = cursos;
        this.usuario = usuario;
    }

    // El examen pide que tengamos getters y setters, así que se corrigen y completan.

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public List<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(List<Curso> cursos) {
        this.cursos = cursos;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}