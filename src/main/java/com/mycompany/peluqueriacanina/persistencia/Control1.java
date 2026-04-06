
package com.mycompany.peluqueriacanina.persistencia;

import com.mycompany.peluqueriacanina.logica.Duenio;
import com.mycompany.peluqueriacanina.logica.Mascota;
import com.mycompany.peluqueriacanina.persistencia.exceptions.NonexistentEntityException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


//Clase controladora de la persistencia con sus métodos para guardar, traer, eliminar y modificar mascotas y dueños
public class Control1 {
    DuenioJpaController cont1=new DuenioJpaController();
    MascotaJpaController cont2=new MascotaJpaController();

    public void guardar(Duenio due, Mascota mas) {
        cont1.create(due);
        cont2.create(mas);
    }

    public List<Mascota> traerMascotas() {
        
        return cont2.findMascotaEntities();
    }

    public void borrarMascota(int num_cliente) {
        try {
            cont2.destroy(num_cliente);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(Control1.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Mascota editarMascota(int num_cliente) {
        return cont2.findMascota(num_cliente);
    }

    public void modificarMascota(Mascota masco) {
        try {
            cont2.edit(masco);
        } catch (Exception ex) {
            Logger.getLogger(Control1.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Duenio traerDuenio(int id_duenio) {
        return cont1.findDuenio(id_duenio);
    }

    public void modificarDuenio(Duenio du) {
        try {
            cont1.edit(du);
        } catch (Exception ex) {
            Logger.getLogger(Control1.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}