Examen de Backend 2 #1 - Corrección del proyecto


Descripción del proyecto

Este proyecto es una aplicación básica de Spring Boot para la gestión de usuarios, docentes y cursos. El objetivo del ejercicio fue analizar, depurar y estructurar correctamente la capa de modelos, así como establecer una conexión funcional a una base de datos relacional.

Listado de errores corregidos
1. Clase Usuario.java
   Error: Anotación @Colun en lugar de @Column.

Solución: Se corrigió a @Column y se añadieron las anotaciones @Column para los atributos que faltaban.

Error: Estrategia de generación de ID incompleta.

Solución: Se completó a @GeneratedValue(strategy = GenerationType.IDENTITY).

Error: Faltaban los getters, setters y constructores adecuados.

Solución: Se agregaron los métodos y constructores para todos los atributos de la clase.

Error: Referencia a la clase TipoUsuario inexistente.

Solución: Se creó el enum TipoUsuario con los valores DOCENTE y ESTUDIANTE.

2. Clase Docente.java
   Error: Anotación @Entit en lugar de @Entity.

Solución: Se corrigió la anotación a @Entity y se agregó la anotación @Table para la tabla docentes.

Error: Faltaba la anotación @Id.

Solución: Se agregó @Id al atributo id.

Error: Faltaban los getters, setters y constructores adecuados.

Solución: Se agregaron los métodos y constructores para todos los atributos de la clase.

3. Clase Curso.java
   Error: Anotación @I en lugar de @Id y @Ge en lugar de @GeneratedValue.

Solución: Se corrigieron las anotaciones a @Id y @GeneratedValue(strategy = GenerationType.IDENTITY).

Error: Faltaban las anotaciones @Table y @Column y un punto y coma.

Solución: Se agregaron @Table y @Column, y se corrigió el error de sintaxis.

Error: Faltaban los getters, setters y constructores adecuados.

Solución: Se agregaron los métodos y constructores para todos los atributos de la clase.

Guía paso a paso para la conexión a la base de datos
Crear la base de datos: En tu sistema de gestión de bases de datos (MySQL o PostgreSQL), crea una base de datos llamada develop_db.

Configurar el archivo application.properties: Abre el archivo que se encuentra en src/main/resources/application.properties.

Añadir las propiedades: Copia y pega la configuración correspondiente a tu base de datos (MySQL o PostgreSQL) que se muestra en este documento.

Ajustar credenciales: Reemplaza tu_usuario_de_mysql y tu_contraseña_de_mysql (o sus equivalentes para PostgreSQL) con tus credenciales locales.

Ejecutar la aplicación: Inicia la aplicación de Spring Boot. Hibernate debería crear las tablas automáticamente.

Recomendaciones para evitar errores similares
Revisar anotaciones: Presta atención a las anotaciones JPA, ya que son cruciales para el mapeo de objetos a tablas de la base de datos.

Usar templates o atajos de teclado: Utiliza los atajos de teclado de tu IDE para generar constructores y métodos get y set. Esto evita errores de sintaxis.

Verificar relaciones: Asegúrate de que las relaciones (@OneToMany, @ManyToOne, etc.) estén bien definidas en ambos lados y que el mappedBy y el JoinColumn sean correctos.

Crear los enum: Si una clase de modelo referencia un enum, asegúrate de que el enum exista y esté definido en la ubicación correcta.