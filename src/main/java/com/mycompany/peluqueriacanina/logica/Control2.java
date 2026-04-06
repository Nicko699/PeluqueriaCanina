
package com.mycompany.peluqueriacanina.logica;

import com.mycompany.peluqueriacanina.persistencia.Control1;
import java.util.List;



public class Control2 {
    Control1 cont3=new Control1();
   
//Metodo para guardar una mascota y su dueño
    public void guardar(String nombre, String raza, String color, String observaciones,
            String nombre_dueño, String celdueño, String alergico, String atencion_especial) {

     Duenio due=new Duenio();

   due.setNombre_duenio(nombre_dueño);
   due.setCel_duenio(celdueño);
   
    Mascota mas=new Mascota();
    mas.setNombre(nombre);
    mas.setRaza(raza);
    mas.setColor(color);
    mas.setObservaciones(observaciones);
    mas.setAlergico(alergico);
    mas.setAtencion_especial(atencion_especial);
    mas.setDuenio2(due);
    
    cont3.guardar(due,mas);
    }

//Metodo para traer la lista de mascotas
    public List<Mascota> traerMascotas() {
        return cont3.traerMascotas();
    }
//Metodo para eliminar una mascota
    public void borrarMascota(int num_cliente) {
        cont3.borrarMascota(num_cliente);
    }

//Metodo para traer una mascota
    public Mascota traerMascota(int num_cliente) {
        return cont3.editarMascota(num_cliente);
    }

//Metodo para modificar una mascota y su dueño
    public void modificarMascota(Mascota masco, String nombre, String raza,
            String color, String observaciones, String alergico, 
            String atencion_especial,String nombre_dueño,String celDueño) {
        masco.setNombre(nombre);
        masco.setRaza(raza);
        masco.setColor(color);
        masco.setObservaciones(observaciones);
        masco.setAtencion_especial(atencion_especial);
        masco.setAlergico(alergico);
        //Modifico la mascota
        cont3.modificarMascota(masco);
        ///Seteo o cambio valores de dueño
        Duenio du=this.buscarDuenio(masco.getDuenio2().getId_duenio());
        du.setNombre_duenio(nombre_dueño);
        du.setCel_duenio(celDueño);
         //Llamar al modificar dueño
        this.modificarDuenio(du);
     }
   
//Metodo para traer un dueño
    private Duenio buscarDuenio(int id_duenio) {
        return cont3.traerDuenio(id_duenio);
    }
//Metodo para modificar un dueño
    private void modificarDuenio(Duenio du) {
        cont3.modificarDuenio(du);
    }

   

  


   
   
   
}