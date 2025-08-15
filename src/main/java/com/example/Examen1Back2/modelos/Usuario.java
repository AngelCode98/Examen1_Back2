package com.example.Examen1Back2.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

// Se corrige la anotación @Entity, que ya estaba bien.
@Entity
@Table(name = "usuarios")
public class Usuario {

    // Se corrige la estrategia de generación, agregando "IDENTITY".
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Se corrige el nombre de la anotación de @Colun a @Column.
    // Es una buena práctica usar esta anotación para definir el nombre de la columna.
    @Column(name = "id_usuario")
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nombre;

    // Se corrige el nombre de la anotación de @Colun a @Column.
    @Column(name = "correo_electronico", unique = true, length = 100)
    private String correoElectronico;

    // Se añade la anotación @Column y se establece una longitud para la contraseña.
    @Column(nullable = false, length = 255)
    private String contraseña;

    // Se añade la anotación @Column y se establece una longitud para el teléfono.
    @Column(length = 20)
    private String telefono;

    @Enumerated(EnumType.STRING)
    private TipoUsuario tipoUsuario;

    // La relación @OneToOne parece correcta, pero el atributo docente no está en el constructor.
    @OneToOne(mappedBy = "usuario")
    @JsonBackReference(value = "docente-usuario")
    private Docente docente;

    // Se ha corregido el constructor para que incluya todos los campos de la clase.
    public Usuario() {
    }

    public Usuario(Integer id, String nombre, String correoElectronico, String contraseña, String telefono, TipoUsuario tipoUsuario, Docente docente) {
        this.id = id;
        this.nombre = nombre;
        this.correoElectronico = correoElectronico;
        this.contraseña = contraseña;
        this.telefono = telefono;
        this.tipoUsuario = tipoUsuario;
        this.docente = docente;
    }

    // El examen solicita que las clases tengan getters y setters adecuados,
    // por lo que los agregamos para todos los atributos.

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

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public Docente getDocente() {
        return docente;
    }

    public void setDocente(Docente docente) {
        this.docente = docente;
    }
}