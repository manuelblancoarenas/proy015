package es.cic.curso25.proy015.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Garaje {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String localizacion; // vamos a suponer que hay un garaje por cada localización (esto, para hacer un findGarajeByLocalizacion)

    private int numeroPlazas;

    private boolean lleno;

    @OneToMany(mappedBy = "garaje", cascade = CascadeType.PERSIST) // ponemos cascade de persist para que si se guarda un garaje se guarden los
                                                                   // coches que haya en él
    @JsonIgnore
    private List<Coche> coches = new ArrayList<>();

    public Garaje() {
        
    }

    public Garaje(Long id, String localizacion, int numeroPlazas, boolean lleno, List<Coche> coches) {
        this.id = id;
        this.localizacion = localizacion;
        this.numeroPlazas = numeroPlazas;
        this.lleno = lleno;
        this.coches = coches;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLocalizacion() {
        return localizacion;
    }

    public void setLocalizacion(String localizacion) {
        this.localizacion = localizacion;
    }

    public int getNumeroPlazas() {
        return numeroPlazas;
    }

    public void setNumeroPlazas(int numeroPlazas) {
        this.numeroPlazas = numeroPlazas;
    }

    public boolean isLleno() {
        return lleno;
    }

    public void setLleno(boolean lleno) {
        this.lleno = lleno;
    }

    public List<Coche> getCoches() {
        return coches;
    }

    public void setCoches(List<Coche> coches) {
        this.coches = coches;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Garaje other = (Garaje) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Garaje [id=" + id + ", localizacion=" + localizacion + ", numeroPlazas=" + numeroPlazas + ", lleno="
                + lleno + "]";
    }



}
