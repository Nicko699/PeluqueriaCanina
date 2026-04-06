# 🐾 Peluquería Canina — Sistema de Gestión

## 📌 Descripción

Sistema de gestión para una peluquería canina desarrollado en **Java** que permite registrar, consultar, modificar y eliminar mascotas junto con la información de sus dueños.
El sistema utiliza **JPA (Java Persistence API)** para la persistencia de datos y está organizado en una **arquitectura en capas (Lógica + Persistencia)**, sin uso de Spring Framework.

---

## 🏗️ Arquitectura del Proyecto

El proyecto sigue una arquitectura en capas:

### 🔹 Capa IGU (Interfaz gráfica)

Contine la parte visible de la aplicacion.

### 🔹 Capa lógica (logica)

Contiene las reglas de negocio y la comunicación con la capa de persistencia.

### 🔹 Capa persistencia (persistencia)

Se encarga de la conexión con la base de datos utilizando **JPA y EntityManager**.

---

## 🧩 Entidades

### 🐶 Mascota

| Campo             | Tipo   | Descripción          |
| ----------------- | ------ | -------------------- |
| id_mascota        | int    | Identificador único  |
| nombre            | String | Nombre de la mascota |
| raza              | String | Raza                 |
| color             | String | Color del pelaje     |
| alergico          | String | Alergias             |
| atencion_especial | String | Cuidados especiales  |
| observaciones     | String | Observaciones        |
| duenio2           | Duenio | Relación OneToOne    |

### 👤 Dueño

| Campo         | Tipo   | Descripción         |
| ------------- | ------ | ------------------- |
| id_duenio     | int    | Identificador único |
| nombre_duenio | String | Nombre del dueño    |
| cel_duenio    | String | Celular             |

---

## ⚙️ Funcionalidades

* ✅ Registrar una mascota junto con su dueño
* 📋 Listar todas las mascotas
* 🔍 Buscar mascota por ID
* ✏️ Editar mascota y dueño
* 🗑️ Eliminar mascota

---

## 🛠️ Tecnologías Utilizadas

* Java
* Java Swing
* JPA (Java Persistence API)
* Hibernate
* MySQL
* NetBeans
* Maven

---

## 🗄️ Configuración de la Base de Datos

1. Crear la base de datos en MySQL:

```sql
CREATE DATABASE peluqueria_canina;
```

2. Configurar el archivo **persistence.xml**:

Ruta:

```
src/main/resources/META-INF/persistence.xml
```

Ejemplo de configuración:

```xml
<persistence xmlns="http://xmlns.jcp.org/xml/ns/persistence"
             version="2.1">
    
    <persistence-unit name="PeluqueriaCaninaPU">
        
        <provider>org.hibernate.jpa.HibernatePersistenceProvider</provider>
        
        <class>logica.Mascota</class>
        <class>logica.Duenio</class>

        <properties>
            <property name="javax.persistence.jdbc.driver" value="com.mysql.cj.jdbc.Driver"/>
            <property name="javax.persistence.jdbc.url" value="jdbc:mysql://localhost:3306/peluqueria_canina"/>
            <property name="javax.persistence.jdbc.user" value="root"/>
            <property name="javax.persistence.jdbc.password" value=""/>
            
            <property name="hibernate.dialect" value="org.hibernate.dialect.MySQL8Dialect"/>
            <property name="hibernate.hbm2ddl.auto" value="update"/>
            <property name="hibernate.show_sql" value="true"/>
        </properties>

    </persistence-unit>
</persistence>
```

---

## ▶️ Cómo Ejecutar el Proyecto

1. Clonar el repositorio:

```bash
git clone https://github.com/tu-usuario/peluqueriacanina.git
```

2. Abrir el proyecto en NetBeans.

3. Crear la base de datos en MySQL.

4. Configurar `persistence.xml` con tu usuario y contraseña de MySQL.

5. Ejecutar el proyecto.

---

## 👨‍💻 Autor

Proyecto desarrollado por **Nicolás Muñoz Díaz** 

📄 Licencia

Este proyecto es de uso no comercial y fue desarrollado como parte de un proyecto para adquirir experiencia.
Se permite el uso, modificación y distribución del código con fines educativos.

Licencia MIT

Copyright (c) 2026 Nicolás Muñoz

Se concede permiso, de forma gratuita, a cualquier persona que obtenga una copia
de este software y de los archivos de documentación asociados, para utilizar el
software sin restricción, incluyendo sin limitación los derechos a usar, copiar,
modificar, fusionar, publicar, distribuir, sublicenciar y/o vender copias del
software, siempre que se incluya el aviso de copyright y esta licencia.
